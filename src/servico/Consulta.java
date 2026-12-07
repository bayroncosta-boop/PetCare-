package servico;

import modelo.Atendimento;

public class Consulta extends Servico {
    private static final long serialVersionUID = 1L;
    private static final double precoFixo = 100.0;

    public Consulta() {
        super("CONSULTA");
    }

    public double getPrecoFixo() {
        return precoFixo;
    }



    @Override
    public double calcularValor(Atendimento atendimento) {
        return precoFixo;
    }
}
