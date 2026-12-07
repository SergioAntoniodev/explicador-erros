package br.com.serz.explicador_erros;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import org.springframework.stereotype.Service;

@Service 
public class ExplicadorDeErros {

    private static final String URL_OLLAMA = "http://localhost:11434/api/chat";
    private static final String MODELO = "meu-assistente";

    private final HttpClient cliente = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    private final Gson gson = new Gson();

    public String explicar(String codigo, String nome) throws Exception {
        JsonObject mensagem = new JsonObject();
        mensagem.addProperty("role", "user");
        mensagem.addProperty("content", codigo + " " + nome);

        JsonArray mensagens = new JsonArray();
        mensagens.add(mensagem);

        JsonObject corpo = new JsonObject();
        corpo.addProperty("model", MODELO);
        corpo.add("messages", mensagens);
        corpo.addProperty("stream", false);
        corpo.addProperty("keep_alive", "30m");

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create(URL_OLLAMA))
                .timeout(Duration.ofSeconds(120))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(corpo)))
                .build();

        HttpResponse<String> resposta = cliente.send(
                requisicao, HttpResponse.BodyHandlers.ofString());

        if (resposta.statusCode() != 200) {
            throw new RuntimeException("Ollama retornou status "
                    + resposta.statusCode() + ": " + resposta.body());
        }

        JsonObject json = gson.fromJson(resposta.body(), JsonObject.class);
        return json.getAsJsonObject("message").get("content").getAsString();
    }
}