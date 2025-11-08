package org.burkina.carnet.sante;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Date;

/**
 * Contrôleur principal pour l'application MOCARD Clean
 */
@Controller
public class MainController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("appName", "MoCard - Système de Santé du Burkina Faso");
        model.addAttribute("version", "1.0.0-SNAPSHOT");
        model.addAttribute("context", "/mocard");
        model.addAttribute("database", "H2 In-Memory");
        model.addAttribute("server", "Spring Boot Embedded Tomcat");
        model.addAttribute("javaVersion", System.getProperty("java.version"));
        model.addAttribute("currentDate", new Date());
        return "index";
    }
}
