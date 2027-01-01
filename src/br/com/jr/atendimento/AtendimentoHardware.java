package br.com.jr.atendimento;

public class AtendimentoHardware implements EstrategiaAtendimento {

    @Override
    public void atender(Chamado chamado) {
        System.out.println("Atendendo chamado #" + chamado.getNumero()
                + " - " + chamado.getDescricao());
        System.out.println("Estratégia: verificar componentes físicos do equipamento.");
    }
}
