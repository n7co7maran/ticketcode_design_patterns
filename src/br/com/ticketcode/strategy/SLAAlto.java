package br.com.ticketcode.strategy;

import java.time.LocalDateTime;

public class SLAAlto implements CalculadoraDeSLA {
    public LocalDateTime calcularPrazo(LocalDateTime abertura) { return abertura.plusHours(8); }
    public String getNivelDescricao() { return "ALTO, atendimento em ate 8 horas"; }
}
