package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

public class SLAPlanejado implements CalculadoraDeSLA {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(168); }
    public String getNivelDescricao() { return "PLANEJADO, atendimento em ate 7 dias"; }
}
