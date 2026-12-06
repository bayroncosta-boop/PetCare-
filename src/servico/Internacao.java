package servico;

import modelo.Atendimento;

public class Internacao extends Servico {
    private static final double valorDiario = 150.0;

    public Internacao() {
        super("INTERNACAO");
    }

    public double getValorDiario() {
        return valorDiario;
    }


    @Override
    public double calcularValor(Atendimento atendimento) {
         return valorDiario * atendimento.getDiasInternacao();
    }
}
