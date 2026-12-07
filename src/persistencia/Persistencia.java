package persistencia;


import negocio.Clinica;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Persistencia {

     public void salvar(Clinica clinica, String caminho) throws IOException {
          try (ObjectOutputStream saida =
                    new ObjectOutputStream(new FileOutputStream(caminho))) {

               saida.writeObject(clinica);
          }
     }
     public Clinica carregar(String caminho) throws IOException, ClassNotFoundException {
          try (ObjectInputStream entrada =
                    new ObjectInputStream(new FileInputStream(caminho))) {

               Clinica clinica = (Clinica) entrada.readObject();
               clinica.atualizarContadores();
               return clinica;
          }
     }
     
}
