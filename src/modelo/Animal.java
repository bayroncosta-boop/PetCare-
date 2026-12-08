

package modelo;
import java.io.Serializable;

public class Animal  implements Serializable{

     private static final long serialVersionUID = 1L;

     private static int proximoId = 1;


     private final int id;
     private String nome;
     private String especie;
     private String porte; // pequeno, medio ou grande
     private Tutor tutor;

     public Animal(String nome, String especie, String porte, Tutor tutor) {
          especie = Especie.validar(especie);
          this.id = proximoId++;
          this.nome = nome;
          this.especie = especie;
          this.porte = porte;
          this.tutor = tutor;
     }

     public int getId() {
          return id;
     }

     public String getNome() {
          return nome;
     }

     public String getEspecie() {
          return especie;
     }

     public String getPorte() {
          return porte;
     }

     public Tutor getTutor() {
          return tutor;
     }
     @Override 
     public String toString(){
          return nome;
     }
     public static void atualizarProximoId(int idExistente) {
          proximoId = Math.max(proximoId, idExistente + 1);
     }
               

     

}
