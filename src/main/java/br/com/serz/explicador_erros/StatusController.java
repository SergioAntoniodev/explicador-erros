package br.com.serz.explicador_erros;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // 
public class StatusController {

   @GetMapping("/status")
    public String status() {
    return "API funcionando";
}
    }    


