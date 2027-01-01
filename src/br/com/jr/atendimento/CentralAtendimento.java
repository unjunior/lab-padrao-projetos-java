package br.com.jr.atendimento;

/**
 * Contexto do padrão Strategy: utiliza uma estratégia,
 * mas não precisa conhecer os detalhes de sua implementação.
 */
public class CentralAtendimento {
    private EstrategiaAtendimento estrategia;

    public CentralAtendimento(EstrategiaAtendimento estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaAtendimento estrategia) {
        this.estrategia = estrategia;
    }

    public void executarAtendimento(Chamado chamado) {
        if (estrategia == null) {
            throw new IllegalStateException("Nenhuma estratégia de atendimento foi definida.");
        }

        estrategia.atender(chamado);
    }
}
