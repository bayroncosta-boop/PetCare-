package servico;

import modelo.Atendimento;

public class BanhoETosa extends Servico {
    private static final long serialVersionUID = 1L;
    private double precoBase;

    public BanhoETosa(String nome, double precoBase) {
        super(nome);
        setPrecoBase(precoBase);
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        if (!Double.isFinite(precoBase) || precoBase < 0) {
            throw new IllegalArgumentException("Preço base inválido.");
        }
        this.precoBase = precoBase;
    }

    @Override
    public boolean verificarCompatibilidade(modelo.Animal animal) {
        String especie = animal.getEspecie();
        return especie != null && !especie.equalsIgnoreCase("ave")
                && !especie.equalsIgnoreCase("aves") && super.verificarCompatibilidade(animal);
    }

    @Override
    public double calcularValor(Atendimento atendimento) {
        String porte = atendimento.getAnimal().getPorte();
        if (porte != null && porte.equalsIgnoreCase("pequeno")) return precoBase;
        if (porte != null && (porte.equalsIgnoreCase("médio") || porte.equalsIgnoreCase("medio"))) return precoBase * 1.5;
        if (porte != null && porte.equalsIgnoreCase("grande")) return precoBase * 2;
        throw new IllegalArgumentException("Informe um porte válido: pequeno, médio ou grande.");
    }

}
