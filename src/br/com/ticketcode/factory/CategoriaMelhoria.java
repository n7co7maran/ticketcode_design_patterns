package br.com.ticketcode.factory;

public class CategoriaMelhoria implements CategoriaTicket {
    public String getNome() { return "Melhoria"; }
    public String getDescricao() { return "Sugestao de aprimoramento do sistema"; }
    public int getPeso() { return 5; }
}
