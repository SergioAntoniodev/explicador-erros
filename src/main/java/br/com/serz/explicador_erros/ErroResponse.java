package br.com.serz.explicador_erros;

// Objeto que representa a RESPOSTA da API (o que volta para quem chamou)
public class ErroResponse {
    private String erroRecebido;
    private String explicacao;
    private String sugestao;

    public ErroResponse(String erroRecebido, String explicacao, String sugestao) {
        this.erroRecebido = erroRecebido;
        this.explicacao = explicacao;
        this.sugestao = sugestao;
    }

    public String getErroRecebido() {
        return erroRecebido;
    }

    public String getExplicacao() {
        return explicacao;
    }

    public String getSugestao() {
        return sugestao;
    }
}