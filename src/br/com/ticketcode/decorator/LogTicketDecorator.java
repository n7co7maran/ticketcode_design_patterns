package br.com.ticketcode.decorator;

import java.time.LocalDateTime;
import br.com.ticketcode.model.Ticket;

public class LogTicketDecorator implements ServicoDeTicket {
    private final ServicoDeTicket interno;

    public LogTicketDecorator(ServicoDeTicket interno) {
        this.interno = interno;
    }

    @Override
    public String registrar(Ticket ticket) {
        String agora = LocalDateTime.now().toString();
        System.out.println("[LOG] " + agora + " - Registrando ticket #"
                + ticket.getNumeroTicket() + " - Solicitante: " + ticket.getEmailSolicitante());
        String resultado = interno.registrar(ticket);
        System.out.println("[LOG] " + agora + " - Ticket #"
                + ticket.getNumeroTicket() + " processado");
        return resultado;
    }
}
