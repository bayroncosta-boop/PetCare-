package modelo;

import java.util.ArrayList;
import java.util.List;

import java.io.Serializable;

public class Tutor  implements Serializable{
     private static final long serialVersionUID = 1L;
     private static int proximoId=1;

     private int id;
     private String nome;
     private String telefone;
     private List<Animal> animais= new ArrayList<>();

     public Tutor(String nome, String telefone) {
          this.id = proximoId++;
          this.nome = nome;
          this.telefone = telefone;

     }
     public void adicionarAnimal(Animal animal) {
          animais.add(animal);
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
     public static void atualizarProximoId(int idExistente) {
          proximoId = Math.max(proximoId, idExistente + 1);
     }
          

     
     
}
