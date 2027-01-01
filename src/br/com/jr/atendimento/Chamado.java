package br.com.jr.atendimento;

public class Chamado {
    private final int numero;
    private final String descricao;

    public Chamado(int numero, String descricao) {
        this.numero = numero;
        this.descricao = descricao;
    }

    public int getNumero() {
        return numero;
    }

    public String getDescricao() {
        return descricao;
    }
}
