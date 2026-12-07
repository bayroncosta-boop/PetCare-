package servico;

import modelo.Atendimento;

public class Cirurgia extends Servico {
    private static final long serialVersionUID = 1L;
    private static final double ValorHora =200.0;

    public Cirurgia() {
        super("CIRURGIA");
    }

    public double getValorHora() {
        return ValorHora;
    }

    @Override
    public double calcularValor(Atendimento atendimento) {
        if (atendimento.getHorasCirurgia() <= 0) {
            throw new IllegalArgumentException("Informe o tempo de cirurgia maior que zero.");
        }
        return atendimento.getCustoMateriais() +
                atendimento.getHorasCirurgia() * ValorHora;
    }

}
