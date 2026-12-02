package br.com.serz.explicador_erros;
public class ErroRequest {
    private String mensagem; // usando encapsulamento para a variável mensagem
    private String codigo; 

    public ErroRequest(String mensagem, String codigo) { // construtor
        this.mensagem = mensagem; // Atribuição
        this.codigo = codigo; // Atribuição 

    }

    public String getMensagem() {
        return mensagem;
    }

    public String getCodigo() {
        return codigo;
    }
}