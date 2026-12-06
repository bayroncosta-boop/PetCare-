public class Consulta extends Servico {
    private double precoFixo;

    public Consulta(String nome, double precoFixo) {
        super(nome);
        this.precoFixo = precoFixo;
    }

    public double getPrecoFixo() {
        return precoFixo;
    }

    public void setPrecoFixo(double precoFixo) {
        this.precoFixo = precoFixo;
    }

    @Override
    public double calcularValor(Atendimento atendimento) {
        return precoFixo;
    }
}
