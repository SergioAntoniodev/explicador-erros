package br.com.serz.explicador_erros;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ErroController {

    private final ExplicadorService explicadorService;

    // Injeção de dependência: o Spring entrega o ExplicadorService pronto para uso
    public ErroController(ExplicadorService explicadorService) {
        this.explicadorService = explicadorService;
    }

    @PostMapping("/api/explicar")
    public ResponseEntity<?> explicar(@RequestBody ErroRequest request) {
        boolean semMensagem = request.getMensagem() == null || request.getMensagem().isBlank();
        boolean semCodigo = request.getCodigo() == null || request.getCodigo().isBlank();

        if (semMensagem && semCodigo) {
            return ResponseEntity.badRequest().body("Envie pelo menos 'mensagem' ou 'codigo'.");
        }

        return ResponseEntity.ok(explicadorService.explicar(request));
    }
}