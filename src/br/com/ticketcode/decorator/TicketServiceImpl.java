package br.com.ticketcode.decorator;

import java.util.ArrayList;
import java.util.List;
import br.com.ticketcode.model.Ticket;

public class TicketServiceImpl implements ServicoDeTicket {
    private final List<Ticket> registrados = new ArrayList<>();

    @Override
    public String registrar(Ticket ticket) {
        registrados.add(ticket);
        return "Ticket #" + ticket.getNumeroTicket() + " registrado com sucesso";
    }
}
