package br.com.ticketcode.factory;

public class CategoriaInfraestrutura implements CategoriaTicket {
    public String getNome() { return "Infraestrutura"; }
    public String getDescricao() { return "Problema de servidor, rede ou ambiente"; }
    public int getPeso() { return 9; }
}
