package br.com.alura.screenmatch.excecao;

public class ErrorDeConversaoAno extends RuntimeException {

    private String mensagem;

    public ErrorDeConversaoAno(String mensagem) {
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
