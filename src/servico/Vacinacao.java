package servico;

import modelo.Atendimento;
import modelo.Animal;
import modelo.Vacina;

public class Vacinacao extends Servico {
    private static final long serialVersionUID = 1L;
    private Vacina vacina; 
    private double preco;
    public Vacinacao( Vacina vacina, double preco) {
        super("VACINACAO");
        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("Preço inválido.");
        }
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
    public boolean verificarCompatibilidade(Animal animal) {
        return super.verificarCompatibilidade(animal) && vacina.verificarCompatibilidade(animal);
    }

    @Override 
     public double calcularValor(Atendimento atendimento){
        return preco;
    }
}
