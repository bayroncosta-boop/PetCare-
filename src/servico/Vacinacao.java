package servico;

import modelo.Atendimento;
import modelo.Vacina;

public class Vacinacao extends Servico {
    private Vacina vacina; 
    private double preco;
    public Vacinacao( Vacina vacina, double preco) {
        super("VACINACAO");
        this.vacina = vacina;
        this.preco = preco;
    }
    public Vacina getVacina() {
        return vacina;
    }
    public double getPreco() {
        return preco;
    }

    @Override 
     public double calcularValor(Atendimento atendimento){
        return preco;
    }
}
