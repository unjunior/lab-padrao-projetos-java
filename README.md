# Sistema de Atendimento de Suporte TI

## Descrição do projeto

O **Sistema de Atendimento de Suporte TI** é um projeto didático desenvolvido em Java puro para praticar o padrão de projeto **Strategy**. A aplicação simula uma central que recebe chamados técnicos e direciona cada solicitação para uma estratégia de atendimento adequada à sua categoria.

O exemplo contempla três estratégias:

- **Hardware:** simula a análise de problemas relacionados aos componentes físicos do equipamento.
- **Software:** simula a análise de problemas no sistema operacional ou em aplicativos.
- **Rede:** simula a verificação de problemas de conexão e comunicação de rede.

A classe `CentralAtendimento` representa o contexto do padrão Strategy. Ela recebe uma implementação da interface `EstrategiaAtendimento` e executa o atendimento sem precisar conhecer os detalhes de cada estratégia. Assim, é possível trocar o comportamento em tempo de execução e adicionar novas estratégias sem alterar a lógica central.

## Estrutura do projeto

```text
src/
└── br/com/jr/atendimento/
    ├── Main.java
    ├── Chamado.java
    ├── CentralAtendimento.java
    ├── EstrategiaAtendimento.java
    ├── AtendimentoHardware.java
    ├── AtendimentoSoftware.java
    └── AtendimentoRede.java
```

## Como executar

1. Abra o projeto em uma IDE Java, como IntelliJ IDEA, Eclipse ou VS Code com suporte a Java.
2. Certifique-se de que o JDK esteja configurado.
3. Execute a classe `Main.java`.
4. Observe no console como a central utiliza estratégias diferentes para atender os chamados de hardware, software e rede.

## Objetivo de aprendizagem

Compreender como o padrão Strategy encapsula comportamentos em classes separadas, permitindo alterná-los sem concentrar vários `if/else` ou `switch` na classe responsável pelo fluxo principal.

> Projeto educacional: as ações de atendimento são simulações exibidas no console; não há integração real com ferramentas de suporte, inventário ou infraestrutura.
