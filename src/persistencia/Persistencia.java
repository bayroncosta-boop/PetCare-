package persistencia;


import negocio.Clinica;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.AtomicMoveNotSupportedException;

public class Persistencia {

     public void salvar(Clinica clinica, String caminho) throws IOException {
          Path destino = Path.of(caminho).toAbsolutePath();
          Path temporario = Files.createTempFile(destino.getParent(), "petcare-", ".tmp");
          try {
               try (ObjectOutputStream saida =
                         new ObjectOutputStream(new FileOutputStream(temporario.toFile()))) {
                    saida.writeObject(clinica);
               }
               try {
                    Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
               } catch (AtomicMoveNotSupportedException erro) {
                    Files.move(temporario, destino, StandardCopyOption.REPLACE_EXISTING);
               }
          } finally {
               Files.deleteIfExists(temporario);
          }
     }
     public Clinica carregar(String caminho) throws IOException, ClassNotFoundException {
          try (ObjectInputStream entrada =
                    new ObjectInputStream(new FileInputStream(caminho))) {

               Clinica clinica = (Clinica) entrada.readObject();
               if (clinica == null) throw new IOException("Arquivo sem dados de clínica.");
               clinica.atualizarContadores();
               return clinica;
          }
     }
     
}
