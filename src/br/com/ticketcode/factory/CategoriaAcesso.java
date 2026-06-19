package br.com.ticketcode.factory;

public class CategoriaAcesso implements CategoriaTicket {
    public String getNome() { return "Acesso"; }
    public String getDescricao() { return "Solicitacao de permissao ou login"; }
    public int getPeso() { return 7; }
}
