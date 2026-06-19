package br.com.ticketcode.adapter;

import java.util.HashMap;
import java.util.Map;
import br.com.ticketcode.model.Ticket;

public class EmailNotificadorAdapter implements NotificadorDeTicket {

    private final SistemaEmailFornecedor fornecedor = new SistemaEmailFornecedor();
    private final Map<Integer, String> emailsPorTicket = new HashMap<>();

    @Override
    public void notificarAbertura(Ticket ticket, String prazoFormatado) {
        emailsPorTicket.put(ticket.getNumeroTicket(), ticket.getEmailSolicitante());

        fornecedor.enviarMensagem(
            ticket.getEmailSolicitante(),
            "Ticket #" + ticket.getNumeroTicket() + " aberto",
            "Titulo: " + ticket.getTitulo() + " | Prazo: " + prazoFormatado);
    }

    @Override
    public void notificarEncerramento(int numeroTicket, String resolucao) {
        String destinatario = emailsPorTicket.getOrDefault(numeroTicket, "desconhecido");

        fornecedor.enviarAlerta(
            destinatario,
            "TICKET_FECHADO",
            "Ticket #" + numeroTicket + " - " + resolucao);
    }
}
