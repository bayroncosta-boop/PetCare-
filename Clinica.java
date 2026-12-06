import java.util.ArrayList;
import java.util.List;

public class Clinica {
    List<Tutor> tutores = new ArrayList<>(); 
    List<Animal> animais = new ArrayList<>();
    List<Profissional> profissionals = new ArrayList<>();
    List<Servico> servicos = new ArrayList<>();
    List<Vacina> Vacinas = new ArrayList<>(); 
    List<RegistroVacinas> registroVacinas = new ArrayList<>(); 
    List<Atendimentos> atendimentos = new ArrayList<>();

    public void cadastrarTutor(Tutor tutor){
        if(tutor == null){
            throw new IllegalArgumentException("É necessario informa um tutor!");
        }
        for (Tutor t: tutores){
            if(t.getId() == tutor.getId()){
                throw new IllegalArgumentException("Já existe um tutor com esse id" + tutor.getId());
            }
        }
        tutores.add(tutor);
    }
    public Tutor consultarTutor(int id){
        for(Tutor t: tutores){
            if(t.getId() == id){
                return t; 
            }
        }
        throw new IllegalArgumentException("Tutor não encontrado" + id);
    }
    public void EditarTutor(Tutor tutor){
        if(tutor == null){
            throw new IllegalArgumentException("É necessario informa um tutor!");
        }
        for(int i = 0; i < tutores.size(); i++){
            if (tutores.get(i).getId() == tutor.getId()) {
                tutores.set(i, tutor);
                return;
            }
        }
        throw new IllegalArgumentException("Tutor não encontrado: " + tutor.getId());
    }
      public void removerTutor(int id) {
        Tutor tutor = consultarTutor(id);
        if (!tutor.getAnimais().isEmpty()) {
            throw new IllegalStateException("Não é possível remover o tutor: ele ainda possui animais cadastrados.");
        }
        tutores.remove(tutor);
    }
}
