package br.com.ticketcode.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ticket {
    private final int numeroTicket;
    private final String titulo;
    private final String descricao;
    private final String emailSolicitante;
    private final String departamento;
    private final String versaoSistema;
    private final List<String> anexos;
    private final boolean urgente;

    private Ticket(Builder b) {
        this.numeroTicket = b.numeroTicket;
        this.titulo = b.titulo;
        this.descricao = b.descricao;
        this.emailSolicitante = b.emailSolicitante;
        this.departamento = b.departamento;
        this.versaoSistema = b.versaoSistema;
        this.anexos = b.anexos;
        this.urgente = b.urgente;
    }

    public int getNumeroTicket() { return numeroTicket; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getEmailSolicitante() { return emailSolicitante; }
    public String getDepartamento() { return departamento; }
    public String getVersaoSistema() { return versaoSistema; }
    public boolean isUrgente() { return urgente; }

    public List<String> getAnexos() {
        return Collections.unmodifiableList(anexos);
    }

    @Override
    public String toString() {
        return "Ticket #" + numeroTicket +
               " | Titulo: " + titulo +
               " | Descricao: " + descricao +
               " | Solicitante: " + emailSolicitante +
               " | Departamento: " + departamento +
               " | Versao: " + versaoSistema +
               " | Anexos: " + anexos +
               " | Urgente: " + urgente;
    }

    public static class Builder {
        private int numeroTicket;
        private String titulo;
        private String descricao;
        private String emailSolicitante;
        private String departamento = "Geral";
        private String versaoSistema = "Nao informada";
        private List<String> anexos = new ArrayList<>();
        private boolean urgente = false;

        public Builder numeroTicket(int n) {
            this.numeroTicket = n; return this;
        }

        public Builder titulo(String t) {
            this.titulo = t; return this;
        }

        public Builder descricao(String d) {
            this.descricao = d; return this;
        }

        public Builder emailSolicitante(String e) {
            this.emailSolicitante = e; return this;
        }

        public Builder departamento(String d) {
            this.departamento = d; return this;
        }

        public Builder versaoSistema(String v) {
            this.versaoSistema = v; return this;
        }

        public Builder anexos(List<String> a) {
            this.anexos = new ArrayList<>(a); return this;
        }

        public Builder urgente(boolean u) {
            this.urgente = u; return this;
        }

        public Ticket build() {
            if (titulo == null || titulo.isBlank())
                throw new IllegalArgumentException("Titulo e obrigatorio");
            if (emailSolicitante == null || !emailSolicitante.contains("@"))
                throw new IllegalArgumentException("E-mail invalido");
            if (descricao == null || descricao.isBlank())
                throw new IllegalArgumentException("Descricao e obrigatoria");
            if (numeroTicket <= 0)
                throw new IllegalArgumentException("Numero do ticket deve ser maior que zero");
            return new Ticket(this);
        }
    }
}
