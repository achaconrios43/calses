package com.example.clases.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class UserControlles {

    @GetMapping({"/", "/login"})
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String username,
                                @RequestParam String password,
                                @RequestParam String ubicacion,
                                Model model) {
        // Aquí puedes agregar la lógica de autenticación y uso de ubicación
        System.out.println("Usuario: " + username);
        System.out.println("Contraseña: " + password);
        System.out.println("Ubicación: " + ubicacion);
        model.addAttribute("mensaje", "Login recibido para " + username + " en " + ubicacion);
        return "login";
    }

}
