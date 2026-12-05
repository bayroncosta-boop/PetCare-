

public class Animal{
     private static int proximoId = 1;


     private final int id;
     private String nome;
     private String especie;
     private int idade;
     private String porte; // pequeno, medio ou grande
     private double peso;
     private Tutor tutor;

     public Animal(String nome, String especie, int idade, String porte, double peso, Tutor tutor) {
          this.id = proximoId++;
          this.nome = nome;
          this.especie = especie;
          this.idade = idade;
          this.porte = porte;
          this.peso = peso;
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

     public int getIdade() {
          return idade;
     }

     public String getPorte() {
          return porte;
     }

     public double getPeso() {
          return peso;
     }

     public Tutor getTutor() {
          return tutor;
     }

     

}