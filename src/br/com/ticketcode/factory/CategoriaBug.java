package br.com.ticketcode.factory;

public class CategoriaBug implements CategoriaTicket {
    public String getNome() { return "Bug"; }
    public String getDescricao() { return "Erro ou comportamento incorreto do sistema"; }
    public int getPeso() { return 10; }
}
