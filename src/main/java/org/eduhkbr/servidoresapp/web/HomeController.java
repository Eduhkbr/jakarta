package org.eduhkbr.servidoresapp.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * CONTROLLER DA PAGINA INICIAL
 *
 * Mapeia a raiz da aplicacao (/) para uma pagina HTML
 * com links para todos os exemplos
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }
}

