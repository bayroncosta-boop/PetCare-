package servico;

import modelo.Atendimento;

public class BanhoETosa extends Servico {
    private double precoBase;

    public BanhoETosa(String nome, double precoBase) {
        super(nome);
        this.precoBase = precoBase;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    @Override
    public double calcularValor(Atendimento atendimento) {
        return  precoBase;
    }

}
