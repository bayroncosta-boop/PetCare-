import java.util.ArrayList;
import java.util.List;

public class Clinica {
     private List<Tutor> tutores = new ArrayList<>();
     private List<Animal> animais = new ArrayList<>();
     private List<Profissional> profissionals = new ArrayList<>();

     public void cadastrarTutor(String nome, String telefone){
          tutores.add(new Tutor(nome, telefone));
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

     
     
     
}
