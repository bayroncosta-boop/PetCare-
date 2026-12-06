package modelo;

import servico.Servico;
import java.util.ArrayList;
import java.util.List;

public class Profissional {
    private static int proximoId=1;

    private int id; 
    private  String nome; 
    private List<String> habilitacoes = new ArrayList<>();
    
    public Profissional(String nome) {
        this.id = proximoId++;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public List<String> getHabilitacoes() {
        return habilitacoes;
    }

    // CONSULTA, BANHO_E_TOSA, INTERNACAO, CIRURGIA, VACINACAO
    public void setHabilitacoes(String habilitacao) {
        if (!List.of("CONSULTA", "BANHO_E_TOSA", "INTERNACAO",
                "CIRURGIA", "VACINACAO").contains(habilitacao)) {
        throw new IllegalArgumentException("Habilitação inválida.");
    }
        this.habilitacoes.add(habilitacao);
    } 

    public boolean podeRealizar(Servico servico){
        for(String h:habilitacoes){
            if(h.equalsIgnoreCase(servico.getNome())){
                return true;
            }
        }
        return false;
    }


    
}
