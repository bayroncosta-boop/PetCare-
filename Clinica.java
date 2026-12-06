import java.util.ArrayList;
import java.util.List;

public class Clinica {
     private List<Tutor> tutores = new ArrayList<>();
     private List<Animal> animais = new ArrayList<>();
     private List<Profissional> profissionals = new ArrayList<>();
     private List<Servico> servicos = new ArrayList<>();
     private List<Vacina> vacinas = new ArrayList<>();

     public void cadastrarTutor(String nome, String telefone){
          tutores.add(new Tutor(nome, telefone));
     }
     public void cadastrarProfissional(String nome, List<String> habilitacoes) {
          Profissional profissional = new Profissional(nome);

          for (String habilitacao : habilitacoes) {
               profissional.setHabilitacoes(habilitacao);
          }

          profissionals.add(profissional);
     }
     public Tutor consultarTutor(int id) {
          for (Tutor tutor : tutores) {
               if (tutor.getId() == id) {
                    return tutor;
               }
          }

          return null;
     }
     public void removerTutor(int id){
          // O tutor deve estar cadastrado na clínica.
          // O tutor não pode possuir nenhum animal cadastrado.
          // O tutor não pode possuir débitos pendentes.
          Tutor tutor =  consultarTutor(id);
          if (tutor == null){
               throw new IllegalArgumentException("Tutor não encontrado.");
          }
          if (!tutor.getAnimais().isEmpty()) {
              throw new IllegalStateException("Tutor possui animais cadastrados");
          }

          if (consultarDebitos(tutor) > 0) {
               throw new IllegalStateException("Tutor possui débitos pendentes.");
               
          }

          tutores.remove(tutor);
     }
     public void cadastrarAnimal(String nome, String especie, String porte, int idTutor){
          for(Tutor tutor: tutores){
               if (tutor.getId()== idTutor){
                    Animal animal =new Animal(nome, especie, porte, tutor);
                    animais.add(animal);
                    tutor.adicionarAnimal(animal);
                    System.out.println("Animal Cadastrado com susseso!");
                    return;
               }
          }
          System.out.println("Animal não encontrado");
     }
     public Animal consultarAnimal(int id){
          for (Animal animal: animais){
               if (animal.getId()==id){
                    return animal;
               }
          }
          return null;
     }
     public void cadastrarServico(Servico servico) {
          servicos.add(servico);
     }
     public void cadastrarVacina(Vacina vacina){
          vacinas.add(vacina);
     }
     
}
