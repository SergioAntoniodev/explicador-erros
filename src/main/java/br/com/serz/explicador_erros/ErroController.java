package br.com.serz.explicador_erros;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ErroController {

    private final ExplicadorDeErros explicador;

    public ErroController(ExplicadorDeErros explicador) {
        this.explicador = explicador;
    }

    @PostMapping("/explicar")
    public ResponseEntity<Map<String, String>> explicar(@RequestBody Map<String, String> dados) {
        String codigo = dados.getOrDefault("codigo", "").trim();
        String nome = dados.getOrDefault("nome", "").trim();

        if (codigo.isEmpty() && nome.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erro", "Informe o número ou o nome do erro."));
        }

        try {
            String explicacao = explicador.explicar(codigo, nome);
            return ResponseEntity.ok(Map.of("explicacao", explicacao));
        } catch (Exception e) {
            return ResponseEntity.status(502)
                    .body(Map.of("erro", "Não foi possível consultar o modelo: " + e.getMessage()));
        }
    }
}