public class Cirurgia extends Servico {
    private double ValorHora;

    public Cirurgia(String nome, double valorHora) {
        super(nome);
        ValorHora = valorHora;
    }

    public double getValorHora() {
        return ValorHora;
    }

    public void setValorHora(double valorHora) {
        ValorHora = valorHora;
    }

    @Override
    public double calcularValor(Atendimento atendimento) {
        return ValorHora;
    }

}
