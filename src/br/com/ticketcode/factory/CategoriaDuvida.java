package br.com.ticketcode.factory;

public class CategoriaDuvida implements CategoriaTicket {
    public String getNome() { return "Duvida"; }
    public String getDescricao() { return "Pergunta sobre uso do sistema"; }
    public int getPeso() { return 2; }
}
