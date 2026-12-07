package br.com.serz.explicador_erros;

public class ErroRequest {
    private String mensagem; // usando encapsulamento para a variável mensagem
    private String codigo;

    // Construtor vazio: o Spring (Jackson) precisa dele para transformar o JSON em objeto
    public ErroRequest() {
    }

    public ErroRequest(String mensagem, String codigo) { // construtor
        this.mensagem = mensagem; // Atribuição
        this.codigo = codigo; // Atribuição
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}