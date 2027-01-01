package br.com.jr.atendimento;

public class AtendimentoRede implements EstrategiaAtendimento {

    @Override
    public void atender(Chamado chamado) {
        System.out.println("Atendendo chamado #" + chamado.getNumero()
                + " - " + chamado.getDescricao());
        System.out.println("Estratégia: verificar conexão, endereço IP e comunicação de rede.");
    }
}
