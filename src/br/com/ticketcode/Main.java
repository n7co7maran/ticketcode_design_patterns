package br.com.ticketcode;

import java.util.List;

import br.com.ticketcode.adapter.EmailNotificadorAdapter;
import br.com.ticketcode.adapter.NotificadorDeTicket;
import br.com.ticketcode.decorator.LogTicketDecorator;
import br.com.ticketcode.decorator.ServicoDeTicket;
import br.com.ticketcode.decorator.TicketServiceImpl;
import br.com.ticketcode.decorator.ValidacaoDuplicidadeDecorator;
import br.com.ticketcode.factory.CategoriaTicket;
import br.com.ticketcode.factory.CategoriaTicketFactory;
import br.com.ticketcode.factory.TipoCategoria;
import br.com.ticketcode.model.Ticket;
import br.com.ticketcode.observer.ConfirmacaoSolicitanteObserver;
import br.com.ticketcode.observer.FilaAtendimentoObserver;
import br.com.ticketcode.observer.MetricasObserver;
import br.com.ticketcode.observer.TicketEventPublisher;
import br.com.ticketcode.observer.TicketFacade;
import br.com.ticketcode.strategy.GerenciadorDeSLA;
import br.com.ticketcode.strategy.NivelUrgencia;
import br.com.ticketcode.strategy.SLAStrategyFactory;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== 1) FACTORY METHOD =====");
        CategoriaTicket bug    = CategoriaTicketFactory.criar(TipoCategoria.BUG);
        CategoriaTicket duvida = CategoriaTicketFactory.criar(TipoCategoria.DUVIDA);
        CategoriaTicket infra  = CategoriaTicketFactory.criar(TipoCategoria.INFRAESTRUTURA);
        for (CategoriaTicket c : List.of(bug, duvida, infra)) {
            System.out.println(c.getNome() + " | " + c.getDescricao() + " | peso " + c.getPeso());
        }

        System.out.println("\n===== 2) BUILDER =====");
        Ticket t1 = new Ticket.Builder()
                .numeroTicket(1)
                .titulo("Sistema fora do ar")
                .descricao("Erro 500 ao tentar logar")
                .emailSolicitante("ana@empresa.com")
                .departamento("Financeiro")
                .versaoSistema("2.3.1")
                .anexos(List.of("print-erro.png", "log.txt"))
                .urgente(true)
                .build();

        Ticket t2 = new Ticket.Builder()
                .numeroTicket(2)
                .titulo("Como exportar relatorio?")
                .descricao("Nao encontro o botao de exportar")
                .emailSolicitante("joao@empresa.com")
                .build();

        System.out.println(t1);
        System.out.println(t2);

        System.out.println("\n-- Tentando criar ticket com e-mail invalido --");
        try {
            new Ticket.Builder()
                    .numeroTicket(99)
                    .titulo("Teste")
                    .descricao("Teste")
                    .emailSolicitante("email-sem-arroba")
                    .build();
        } catch (Exception e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        }

        System.out.println("\n===== 3) STRATEGY (SLA) =====");
        GerenciadorDeSLA gerenciador = new GerenciadorDeSLA();
        gerenciador.exibirPrazo(t1, SLAStrategyFactory.criar(NivelUrgencia.CRITICO));
        gerenciador.exibirPrazo(t2, SLAStrategyFactory.criar(NivelUrgencia.BAIXO));
        gerenciador.exibirPrazo(t2, SLAStrategyFactory.criar(NivelUrgencia.PLANEJADO));

        System.out.println("\n===== 4) ADAPTER (E-mail) =====");
        NotificadorDeTicket notificador = new EmailNotificadorAdapter();
        notificador.notificarAbertura(t1, "4 horas");
        notificador.notificarEncerramento(t1.getNumeroTicket(), "Servidor reiniciado, problema resolvido");

        System.out.println("\n===== 5) DECORATOR (Servico) =====");
        ServicoDeTicket servico =
                new LogTicketDecorator(
                        new ValidacaoDuplicidadeDecorator(
                                new TicketServiceImpl()));
        System.out.println(servico.registrar(t1));
        System.out.println(servico.registrar(t2));
        System.out.println("-- Tentando registrar ticket repetido (#1) --");
        try {
            servico.registrar(t1);
        } catch (IllegalStateException e) {
            System.out.println("Bloqueado pelo decorator: " + e.getMessage());
        }

        System.out.println("\n===== 6) OBSERVER =====");
        TicketEventPublisher publisher = new TicketEventPublisher();
        FilaAtendimentoObserver fila = new FilaAtendimentoObserver();
        publisher.registrar(new ConfirmacaoSolicitanteObserver());
        publisher.registrar(fila);
        publisher.registrar(new MetricasObserver());

        TicketFacade facade = new TicketFacade(publisher);

        Ticket t3 = new Ticket.Builder()
                .numeroTicket(3).titulo("Servidor lento")
                .descricao("Lentidao no horario de pico")
                .emailSolicitante("carla@empresa.com").build();
        Ticket t4 = new Ticket.Builder()
                .numeroTicket(4).titulo("Solicitar acesso ao painel")
                .descricao("Preciso de permissao de admin")
                .emailSolicitante("rui@empresa.com").build();

        facade.abrirTicket(t1, NivelUrgencia.CRITICO, bug);
        facade.abrirTicket(t2, NivelUrgencia.BAIXO, duvida);
        facade.abrirTicket(t3, NivelUrgencia.ALTO, infra);
        facade.abrirTicket(t4, NivelUrgencia.MEDIO, bug);

        System.out.println();
        fila.exibirFila();

        System.out.println("\n====== FIM ======");
    }
}
