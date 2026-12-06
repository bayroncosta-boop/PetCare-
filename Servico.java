import java.util.ArrayList;
import java.util.List;

public abstract class Servico {
    private String nome;
    private List<String> especiesPermitidas;

    public Servico(String nome, List<String> especiesPermitidas) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Serviço: informe o nome.");
        }
        if (especiesPermitidas == null || especiesPermitidas.isEmpty()) {
            throw new IllegalArgumentException("Serviço " + nome + ": informe pelo menos uma espécie permitida.");
        }
        this.nome = nome;
        this.especiesPermitidas = especiesPermitidas;
    }
    public boolean verificarCompatibilidade(Animal animal) {
        if (animal == null) {
            throw new IllegalArgumentException("Serviço " + nome + ": animal nulo.");
        }
        for (String especie : especiesPermitidas) {
            if (especie.equalsIgnoreCase(animal.getEspecie())) {
                return true;
            }
        }
        return false;
    }
    public abstract double calcularValor(Atendimento atendimento);
    public String getNome() { return nome; }

    public List<String> getEspeciesPermitidas() {
        return new ArrayList<>(especiesPermitidas); // devolve cópia
    }
}
