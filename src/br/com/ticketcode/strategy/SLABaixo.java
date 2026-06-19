package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

public class SLABaixo implements CalculadoraDeSLA {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(72); }
    public String getNivelDescricao() { return "BAIXO, atendimento em ate 72 horas"; }
}
