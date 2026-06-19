# TicketCode - Projeto de referencia (6 padroes de projeto)

Projeto completo e funcional, so para CONSULTA enquanto voce monta o seu.

## Como abrir no IntelliJ
1. File > Open... > selecione a pasta `ticketcode`.
2. Marque a pasta `src` como Sources Root (botao direito em `src` > Mark Directory as > Sources Root) caso ainda nao esteja azul.
3. Abra `src/br/com/ticketcode/Main.java` e clique no "play" verde ao lado do `main`.

## Mapa dos pacotes
- model/      -> Ticket (BUILDER aninhado dentro dele)
- factory/    -> CategoriaTicket + concretas + CategoriaTicketFactory (FACTORY METHOD)
- strategy/   -> CalculadoraDeSLA + concretas + Factory + GerenciadorDeSLA (STRATEGY)
- adapter/    -> NotificadorDeTicket + SistemaEmailFornecedor + EmailNotificadorAdapter (ADAPTER)
- decorator/  -> ServicoDeTicket + TicketServiceImpl + 2 decorators (DECORATOR)
- observer/   -> Evento + Observer + 3 concretos + Publisher + Facade (OBSERVER)
- Main.java   -> demonstracao integrada dos 6 padroes

## Nota sobre o Adapter
No `notificarEncerramento(int numeroTicket, String resolucao)` o enunciado pede usar
o e-mail do solicitante como destinatario, mas a assinatura nao recebe o e-mail.
Aqui usamos um destinatario derivado do numero do ticket. Vale confirmar com o professor.
