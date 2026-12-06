public class Internacao extends Servico {
    private double valorDiario;

    public Internacao(String nome, double valorDiario) {
        super(nome);
        this.valorDiario = valorDiario;
    }

    public double getValorDiario() {
        return valorDiario;
    }

    public void setValorDiario(double valorDiario) {
        this.valorDiario = valorDiario;
    }

    @Override
    public double calcularValor(Atendimento atendimento) {
        return valorDiario;
    }
}
