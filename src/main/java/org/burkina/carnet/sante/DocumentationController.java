package org.burkina.carnet.sante;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Contrôleur pour la documentation MOCARD
 */
@Controller
public class DocumentationController {

    @GetMapping("/documentation")
    public String documentation(Model model) {
        model.addAttribute("appName", "MoCard - Système de Santé du Burkina Faso");
        model.addAttribute("version", "1.0.0-SNAPSHOT");
        return "documentation/index";
    }
}