package it.unicam.SmartTraffic.backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller 
public class AuthenticationController {

    @GetMapping("/")
    public String mostraForm() {
        return "authentication"; 
    }

    @PostMapping("/accedi")
    public String gestisciAccesso(
            @RequestParam String nome,
            @RequestParam String cognome,
            @RequestParam String email) {
        
        System.out.println("Accesso tentato da: " + nome + " " + cognome + " (" + email + ")");
        
        return "authentication"; 
    }
}


