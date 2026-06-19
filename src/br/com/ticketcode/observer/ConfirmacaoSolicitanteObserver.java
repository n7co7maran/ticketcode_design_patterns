package br.com.ticketcode.observer;

public class ConfirmacaoSolicitanteObserver implements TicketAbertoObserver {
    @Override
    public void aoAbrirTicket(TicketAbertoEvento evento) {
        System.out.println("[CONFIRMACAO] E-mail enviado para " + evento.getEmailSolicitante()
                + " - Ticket #" + evento.getNumeroTicket() + " recebido. Prazo: "
                + evento.getPrazoAtendimento());
    }
}
