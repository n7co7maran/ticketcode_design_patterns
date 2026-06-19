package br.com.ticketcode.factory;

public class CategoriaTicketFactory {
    public static CategoriaTicket criar(TipoCategoria tipo) {
        if (tipo == null)
            throw new IllegalArgumentException("Tipo nao pode ser nulo");
        switch (tipo) {
            case BUG:            return new CategoriaBug();
            case MELHORIA:       return new CategoriaMelhoria();
            case DUVIDA:         return new CategoriaDuvida();
            case ACESSO:         return new CategoriaAcesso();
            case INFRAESTRUTURA: return new CategoriaInfraestrutura();
            default: throw new IllegalArgumentException("Tipo desconhecido");
        }
    }
}
