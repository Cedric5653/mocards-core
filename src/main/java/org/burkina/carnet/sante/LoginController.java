package org.burkina.carnet.sante;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Contrôleur pour la page de connexion MOCARD
 */
@Controller
@RequestMapping("/mocard")
public class LoginController {

    @GetMapping("/spa/login")
    public String spaLogin(Model model) {
        model.addAttribute("appName", "MOCARD");
        model.addAttribute("title", "Login - MOCARD");
        return "login";
    }
    
    @GetMapping("/login")
    public String login(@RequestParam(required = false) String error, Model model) {
        model.addAttribute("appName", "MOCARD");
        model.addAttribute("title", "Login - MOCARD");
        model.addAttribute("error", error);
        return "login";
    }
    
    @PostMapping("/login")
    public String processLogin(@RequestParam String username, 
                              @RequestParam String password, 
                              RedirectAttributes redirectAttributes,
                              Model model) {
        
        // Validation basique des identifiants
        if (username == null || username.trim().isEmpty()) {
            model.addAttribute("error", "Le nom d'utilisateur est requis");
            model.addAttribute("appName", "MOCARD");
            model.addAttribute("title", "Login - MOCARD");
            return "login";
        }
        
        if (password == null || password.trim().isEmpty()) {
            model.addAttribute("error", "Le mot de passe est requis");
            model.addAttribute("appName", "MOCARD");
            model.addAttribute("title", "Login - MOCARD");
            return "login";
        }
        
        // Validation des identifiants spécifiques
        String validUsername = "mocard";
        String validPassword = "Mocard123";
        
        if (!validUsername.equals(username.trim())) {
            model.addAttribute("error", "Nom d'utilisateur ou mot de passe incorrect");
            model.addAttribute("appName", "MOCARD");
            model.addAttribute("title", "Login - MOCARD");
            return "login";
        }
        
        if (!validPassword.equals(password)) {
            model.addAttribute("error", "Nom d'utilisateur ou mot de passe incorrect");
            model.addAttribute("appName", "MOCARD");
            model.addAttribute("title", "Login - MOCARD");
            return "login";
        }
        
        // Connexion réussie
        System.out.println("Login successful - Username: " + username);
        
        // Redirect to home page after "login"
        redirectAttributes.addFlashAttribute("success", "Connexion réussie");
        return "redirect:/";
    }
    
    @GetMapping("/logout")
    public String logout(Model model) {
        model.addAttribute("appName", "MOCARD");
        model.addAttribute("title", "Logout - MOCARD");
        return "logout";
    }
}

