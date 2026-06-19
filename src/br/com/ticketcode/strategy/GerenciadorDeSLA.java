package br.com.ticketcode.strategy;

import java.time.LocalDateTime;
import br.com.ticketcode.model.Ticket;

public class GerenciadorDeSLA {
    public void exibirPrazo(Ticket ticket, CalculadoraDeSLA estrategia) {
        LocalDateTime prazo = estrategia.calcularPrazo(LocalDateTime.now());
        System.out.println("Ticket #" + ticket.getNumeroTicket()
                + " | Nivel: " + estrategia.getNivelDescricao()
                + " | Prazo: " + prazo);
    }
}
