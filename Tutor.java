import java.util.List;

public class Tutor {
     private static int proximoId=1;

     private int id;
     private String nome;
     private String telefone;
     private List<Animal> animais;

     public Tutor(String nome, String telefone, List<Animal> animais) {
          this.id = proximoId++;
          this.nome = nome;
          this.telefone = telefone;
          this.animais = animais;
     }

     public int getId() {
          return id;
     }

     public String getNome() {
          return nome;
     }

     public String getTelefone() {
          return telefone;
     }

     public List<Animal> getAnimais() {
          return animais;
     }

     

     
     
}
