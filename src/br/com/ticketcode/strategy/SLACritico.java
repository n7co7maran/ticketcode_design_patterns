package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

public class SLACritico implements CalculadoraDeSLA {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(4); }
    public String getNivelDescricao() { return "CRITICO, atendimento em ate 4 horas"; }
}
