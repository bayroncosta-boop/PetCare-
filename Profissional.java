import java.util.ArrayList;
import java.util.List;

public class Profissional {
    private static int proximoId=1;

    private int id; 
    private  String nome; 
    private List<String> habilitacoes;
    
    public Profissional(String nome) {
        this.id = proximoId++;
        this.nome = nome;
        this.habilitacoes = new ArrayList<>();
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
