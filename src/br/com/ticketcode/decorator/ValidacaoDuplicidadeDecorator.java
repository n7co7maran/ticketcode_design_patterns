package br.com.ticketcode.decorator;

import java.util.HashSet;
import java.util.Set;
import br.com.ticketcode.model.Ticket;

public class ValidacaoDuplicidadeDecorator implements ServicoDeTicket {
    private final ServicoDeTicket interno;
    private final Set<Integer> numeros = new HashSet<>();

    public ValidacaoDuplicidadeDecorator(ServicoDeTicket interno) {
        this.interno = interno;
    }

    @Override
    public String registrar(Ticket ticket) {
        if (numeros.contains(ticket.getNumeroTicket()))
            throw new IllegalStateException("Ticket #" + ticket.getNumeroTicket() + " ja existe no sistema");
        numeros.add(ticket.getNumeroTicket());
        return interno.registrar(ticket);
    }
}
