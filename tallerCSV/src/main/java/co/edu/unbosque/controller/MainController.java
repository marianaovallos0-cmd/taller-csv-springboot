package co.edu.unbosque.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("titulo", "Procesador de Archivos CSV");
        return "index"; // Vista ubicada en templates/index.html
    }
}
