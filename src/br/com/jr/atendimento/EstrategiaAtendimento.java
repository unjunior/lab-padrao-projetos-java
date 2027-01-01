package br.com.jr.atendimento;

/**
 * Contrato para as diferentes formas de atendimento de um chamado.
 * Cada estratégia implementa sua própria maneira de tratar a solicitação.
 */
public interface EstrategiaAtendimento {
    void atender(Chamado chamado);
}
