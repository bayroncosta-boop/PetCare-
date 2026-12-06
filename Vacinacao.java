public class Vacinacao extends Servico {
    private Vacina vacina; 
    private double preco;
    public Vacinacao(String nome, Vacina vacina, double preco) {
        super(nome);
        this.vacina = vacina;
        this.preco = preco;
    }
    public Vacina getVacina() {
        return vacina;
    }
    public void setVacina(Vacina vacina) {
        this.vacina = vacina;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    } 

    @Override 
     public double calcularValor(Atendimento atendimento){
        return preco;
    }
}
