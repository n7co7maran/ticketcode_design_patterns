package br.com.ticketcode.strategy;

public class SLAStrategyFactory {
    public static CalculadoraDeSLA criar(NivelUrgencia nivel) {
        if (nivel == null)
            throw new IllegalArgumentException("Nivel nao pode ser nulo");
        switch (nivel) {
            case CRITICO:   return new SLACritico();
            case ALTO:      return new SLAAlto();
            case MEDIO:     return new SLAMedio();
            case BAIXO:     return new SLABaixo();
            case PLANEJADO: return new SLAPlanejado();
            default: throw new IllegalArgumentException("Nivel desconhecido");
        }
    }
}
