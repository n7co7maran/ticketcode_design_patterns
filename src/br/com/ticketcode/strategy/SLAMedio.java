package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

public class SLAMedio implements CalculadoraDeSLA {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(24); }
    public String getNivelDescricao() { return "MEDIO, atendimento em ate 24 horas"; }
}
