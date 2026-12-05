import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.time.LocalDate;

public class Agenta {
    private List<Atendimentos> atendimento =  new ArrayList<>();
    

    public void Agentar(Atendimentos atendimento){
        atendimento.add(atendimento);
    }
    
    public void cancelar(int id){
        Iterator<Atendimentos> iterator = Atendimentos.iterador();
        while (iterator.hasNext()) { 
            Atendimentos atendimentos = iterator.next();
            for(Atendimentos atendimento: atendimento){
                if(atendimento.getId() == id){
                  iterator.remove();
                  System.out.println("Atendimento Cancelado!");
                  return;
                }
            }
            System.out.println("Atendimento não encontrado!");
        }
    }

    
}
