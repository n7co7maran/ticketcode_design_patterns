package br.com.ticketcode.observer;

import java.util.HashMap;
import java.util.Map;

public class MetricasObserver implements TicketAbertoObserver {
    private final Map<String, Integer> contagem = new HashMap<>();

    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        contagem.merge(evento.getNomeCategoria(), 1, Integer::sum);
        System.out.println("[METRICAS] Categoria '" + evento.getNomeCategoria()
                + "': " + contagem.get(evento.getNomeCategoria()) + " ticket(s) aberto(s) no total");
    }
}
