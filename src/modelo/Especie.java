package modelo;

import java.util.List;

public final class Especie {
     public static final List<String> DISPONIVEIS = List.of("Cachorro", "Gato", "Ave", "Cavalo");

     private Especie() {
     }

     public static String validar(String especie) {
          for (String disponivel : DISPONIVEIS) {
               if (disponivel.equalsIgnoreCase(especie == null ? "" : especie.trim())) {
                    return disponivel;
               }
          }
          throw new IllegalArgumentException("Espécie inválida. Escolha cachorro, gato, ave ou cavalo.");
     }
}
