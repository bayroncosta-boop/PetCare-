package servico;

import modelo.Atendimento;

public class Internacao extends Servico {
    private static final long serialVersionUID = 1L;
    private static final double valorDiario = 150.0;

    public Internacao() {
        super("INTERNACAO");
    }

    public double getValorDiario() {
        return valorDiario;
    }


    @Override
    public double calcularValor(Atendimento atendimento) {
         if (atendimento.getDiasInternacao() <= 0) {
             throw new IllegalArgumentException("Informe pelo menos um dia de internação.");
         }
         return valorDiario * atendimento.getDiasInternacao();
    }
}
