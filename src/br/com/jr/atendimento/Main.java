package br.com.jr.atendimento;

public class Main {

    public static void main(String[] args) {
        Chamado chamadoHardware = new Chamado(1, "Computador não liga");
        Chamado chamadoSoftware = new Chamado(2, "Aplicativo não abre");
        Chamado chamadoRede = new Chamado(3, "Computador sem acesso à internet");

        CentralAtendimento central =
                new CentralAtendimento(new AtendimentoHardware());

        central.executarAtendimento(chamadoHardware);

        central.setEstrategia(new AtendimentoSoftware());
        central.executarAtendimento(chamadoSoftware);

        central.setEstrategia(new AtendimentoRede());
        central.executarAtendimento(chamadoRede);
    }
}
