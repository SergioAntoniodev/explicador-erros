package br.com.serz.explicador_erros;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

// @Service: marca a classe onde fica a "lógica de negócio" (as regras do projeto)
@Service
public class ExplicadorService {

    // Base de conhecimento: palavra-chave -> { explicação, sugestão }
    private final Map<String, String[]> baseDeErros = new LinkedHashMap<>();

    public ExplicadorService() {
        baseDeErros.put("nullpointerexception", new String[] {
            "Você tentou usar um objeto que está null (vazio, sem valor).",
            "Verifique se a variável foi inicializada antes de usá-la (ex: if (obj != null))."
        });
        baseDeErros.put("arrayindexoutofbounds", new String[] {
            "Você tentou acessar uma posição do array que não existe.",
            "Lembre que o índice começa em 0 e vai até tamanho - 1."
        });
        baseDeErros.put("classnotfound", new String[] {
            "O Java não encontrou uma classe que o programa precisa.",
            "Confira o nome/pacote da classe e se a dependência está no pom.xml."
        });
        baseDeErros.put("numberformatexception", new String[] {
            "Você tentou converter um texto em número, mas o texto não é um número válido.",
            "Valide o texto antes de converter (ex: Integer.parseInt)."
        });
        baseDeErros.put("404", new String[] {
            "O endereço (URL) acessado não existe no servidor.",
            "Confira se a rota está escrita certo e se o controller tem esse @GetMapping/@PostMapping."
        });
        baseDeErros.put("500", new String[] {
            "Aconteceu um erro interno no servidor (geralmente uma exceção no código).",
            "Olhe o log do console: ele mostra a linha exata onde o erro aconteceu."
        });
    }

    public ErroResponse explicar(ErroRequest request) {
        // Junta mensagem + código num texto só, em minúsculo, para facilitar a busca
        String textoBusca = ((request.getMensagem() == null ? "" : request.getMensagem()) + " "
                + (request.getCodigo() == null ? "" : request.getCodigo())).toLowerCase();

        for (Map.Entry<String, String[]> entrada : baseDeErros.entrySet()) {
            if (textoBusca.contains(entrada.getKey())) {
                return new ErroResponse(request.getMensagem(), entrada.getValue()[0], entrada.getValue()[1]);
            }
        }

        // Se não achou nada na base:
        return new ErroResponse(
            request.getMensagem(),
            "Ainda não conheço esse erro.",
            "Copie a primeira linha do erro e pesquise no Google ou no Stack Overflow."
        );
    }
}