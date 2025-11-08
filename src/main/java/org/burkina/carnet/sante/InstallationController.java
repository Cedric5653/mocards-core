package org.burkina.carnet.sante;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

/**
 * Contrôleur pour l'assistant d'installation MOCARD
 */
@Controller
@RequestMapping("/installation")
public class InstallationController {

    @Autowired
    private DatabaseService databaseService;

    @GetMapping("/welcome")
    public String welcome(Model model) {
        model.addAttribute("appName", "MoCard - Système de Santé du Burkina Faso");
        model.addAttribute("version", "1.0.0-SNAPSHOT");
        return "installation/welcome";
    }
    
    @GetMapping("/language")
    public String language(Model model) {
        model.addAttribute("appName", "MoCard - Système de Santé du Burkina Faso");
        return "installation/language";
    }
    
    @PostMapping("/language")
    public String saveLanguage(@RequestParam String language, RedirectAttributes redirectAttributes) {
        System.out.println("Selected language: " + language);
        redirectAttributes.addFlashAttribute("message", "Langue sélectionnée: " + language);
        return "redirect:/installation/database";
    }
    
    @GetMapping("/database")
    public String database(Model model) {
        model.addAttribute("appName", "MoCard - Système de Santé du Burkina Faso");
        return "installation/database";
    }
    
    @PostMapping("/database")
    public String saveDatabase(@RequestParam String dbType,
                               @RequestParam(required = false) String host,
                               @RequestParam(required = false) String port,
                               @RequestParam(required = false) String dbname,
                               @RequestParam(required = false) String username,
                               @RequestParam(required = false) String password,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        
        System.out.println("Database configuration:");
        System.out.println("Type: " + dbType);
        
        if ("mysql".equals(dbType)) {
            System.out.println("MySQL Configuration:");
            System.out.println("  Host: " + host);
            System.out.println("  Port: " + port);
            System.out.println("  Database: " + dbname);
            System.out.println("  Username: " + username);
            System.out.println("  Password length: " + (password != null ? password.length() : 0));
            System.out.println("  Password is empty: " + (password == null || password.isEmpty()));
            
            try {
                // Créer la base de données MySQL
                boolean success = databaseService.createMySQLDatabase(host, port, dbname, username, password);
                
                if (success) {
                    // Stocker les informations MySQL dans la SESSION pour les réutiliser lors de la création de l'admin
                    String actualPassword = (password == null || password.isEmpty()) ? "" : password.trim().replaceAll("[\\p{Cntrl}]", "");
                    session.setAttribute("mysqlHost", host);
                    session.setAttribute("mysqlPort", port);
                    session.setAttribute("mysqlDbname", dbname);
                    session.setAttribute("mysqlUsername", username);
                    session.setAttribute("mysqlPassword", actualPassword);
                    
                    System.out.println("✓ Paramètres MySQL sauvegardés dans la session:");
                    System.out.println("  Host: " + host);
                    System.out.println("  Port: " + port);
                    System.out.println("  Database: " + dbname);
                    System.out.println("  Username: " + username);
                    System.out.println("  Password length: " + actualPassword.length());
                    
                    redirectAttributes.addFlashAttribute("success", 
                        "Base de données MySQL créée avec succès !");
                } else {
                    redirectAttributes.addFlashAttribute("error", 
                        "Erreur lors de la création de la base de données MySQL. Vérifiez vos paramètres de connexion.");
                }
            } catch (Exception e) {
                System.err.println("Erreur lors de la création de la base MySQL: " + e.getMessage());
                redirectAttributes.addFlashAttribute("error", 
                    "Erreur lors de la création de la base de données: " + e.getMessage());
            }
        } else {
            redirectAttributes.addFlashAttribute("success", "Configuration H2 sauvegardée");
        }
        
        return "redirect:/installation/admin";
    }
    
    @GetMapping("/admin")
    public String admin(HttpSession session, Model model) {
        model.addAttribute("appName", "MoCard - Système de Santé du Burkina Faso");
        
        // Récupérer les valeurs MySQL depuis la session
        String host = (String) session.getAttribute("mysqlHost");
        String port = (String) session.getAttribute("mysqlPort");
        String dbname = (String) session.getAttribute("mysqlDbname");
        String dbUsername = (String) session.getAttribute("mysqlUsername");
        String dbPassword = (String) session.getAttribute("mysqlPassword");
        
        // Debug
        System.out.println("GET /admin - Session attributes:");
        System.out.println("  mysqlHost: " + host);
        System.out.println("  mysqlPort: " + port);
        System.out.println("  mysqlDbname: " + dbname);
        System.out.println("  mysqlUsername: " + dbUsername);
        System.out.println("  mysqlPassword length: " + (dbPassword != null ? dbPassword.length() : 0));
        
        model.addAttribute("host", host != null ? host : "localhost");
        model.addAttribute("port", port != null ? port : "3306");
        model.addAttribute("dbname", dbname != null ? dbname : "mocard");
        model.addAttribute("dbUsername", dbUsername != null ? dbUsername : "root");
        model.addAttribute("dbPassword", dbPassword != null ? dbPassword : "");
        
        return "installation/admin";
    }
    
    @PostMapping("/admin")
    public String saveAdmin(@RequestParam String username,
                            @RequestParam String password,
                            @RequestParam String email,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        
        System.out.println("Admin user creation:");
        System.out.println("  Username: " + username);
        System.out.println("  Email: " + email);
        
        // Récupérer les informations MySQL depuis la session
        String host = (String) session.getAttribute("mysqlHost");
        String port = (String) session.getAttribute("mysqlPort");
        String dbname = (String) session.getAttribute("mysqlDbname");
        String dbUsername = (String) session.getAttribute("mysqlUsername");
        String dbPassword = (String) session.getAttribute("mysqlPassword");
        
        System.out.println("MySQL connection params from session:");
        System.out.println("  host: " + host);
        System.out.println("  port: " + port);
        System.out.println("  dbname: " + dbname);
        System.out.println("  dbUsername: " + dbUsername);
        System.out.println("  dbPassword length: " + (dbPassword != null ? dbPassword.length() : 0));
        
        // Vérifier si les informations MySQL sont disponibles
        if (host != null && port != null && dbname != null && dbUsername != null) {
            try {
                // Le mot de passe est déjà nettoyé dans la session
                String cleanDbPassword = (dbPassword != null) ? dbPassword : "";
                
                // Créer l'utilisateur dans la base de données MySQL
                boolean success = databaseService.createUser(host, port, dbname, dbUsername, cleanDbPassword, 
                                                             username, password, email);
                
                if (success) {
                    redirectAttributes.addFlashAttribute("success", 
                        "Utilisateur administrateur '" + username + "' créé avec succès !");
                    // Nettoyer la session après succès
                    session.removeAttribute("mysqlHost");
                    session.removeAttribute("mysqlPort");
                    session.removeAttribute("mysqlDbname");
                    session.removeAttribute("mysqlUsername");
                    session.removeAttribute("mysqlPassword");
                } else {
                    redirectAttributes.addFlashAttribute("error", 
                        "Erreur lors de la création de l'utilisateur dans la base de données.");
                }
            } catch (Exception e) {
                System.err.println("Erreur lors de la création de l'utilisateur: " + e.getMessage());
                e.printStackTrace();
                redirectAttributes.addFlashAttribute("error", 
                    "Erreur lors de la création de l'utilisateur: " + e.getMessage());
            }
        } else {
            // Si pas de MySQL configuré, juste log (H2)
            redirectAttributes.addFlashAttribute("success", 
                "Utilisateur administrateur créé (H2): " + username);
        }
        
        return "redirect:/installation/completion";
    }
    
    @GetMapping("/completion")
    public String completion(Model model) {
        model.addAttribute("appName", "MoCard - Système de Santé du Burkina Faso");
        return "installation/completion";
    }
}
