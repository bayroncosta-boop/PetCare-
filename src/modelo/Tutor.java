package modelo;

import java.util.ArrayList;
import java.util.List;

public class Tutor {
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
     

     
     
}
