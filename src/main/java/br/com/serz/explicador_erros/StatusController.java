package br.com.serz.explicador_erros;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // 
public class StatusController {

    @GetMapping("/api/status") // Alterei o endpoint para /api/status
    public String verificarStatus() {
        return "Api funcionando";
    }    
}

