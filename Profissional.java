import java.util.List;

public class Profissional {
    private int id; 
    private  String nome; 
    private List<String> habilitacoes;
    
    public Profissional(int id, String nome, List<String> habilitacoes) {
        this.id = id;
        this.nome = nome;
        this.habilitacoes = habilitacoes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<String> getHabilitacoes() {
        return habilitacoes;
    }

    public void setHabilitacoes(List<String> habilitacoes) {
        this.habilitacoes = habilitacoes;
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
