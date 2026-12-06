package servico;

import modelo.Atendimento;

public class Cirurgia extends Servico {
    private static final double ValorHora =200.0;

    public Cirurgia() {
        super("CIRURGIA");
    }

    public double getValorHora() {
        return ValorHora;
    }

    @Override
    public double calcularValor(Atendimento atendimento) {
        return atendimento.getCustoMateriais() +
                atendimento.getHorasCirurgia() * ValorHora;
    }

}
