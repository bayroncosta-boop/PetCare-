import modelo.Tutor;
import negocio.Clinica;
import persistencia.Persistencia;
import java.io.File;

public class TestePersistencia {
    public static void main(String[] args) {
        Persistencia persistencia = new Persistencia();
        String caminho = args.length > 1 ? args[1] : "dados.dat";
        File arquivo = new File(caminho);

        try {
            if (args.length == 0 && (!arquivo.exists() || arquivo.length() == 0)) {
                Clinica clinica = new Clinica();
                clinica.cadastrarTutor("Ana", "99999-9999");
                persistencia.salvar(clinica, caminho);
                System.out.println("Clínica de exemplo salva em: " + arquivo.getAbsolutePath());
            }
            if (args.length > 0 && args[0].equals("salvar")) {
                if (arquivo.exists() && arquivo.length() > 0) {
                    System.out.println("O arquivo já existe e não será substituído: " + arquivo.getAbsolutePath());
                    return;
                }
                Clinica clinica = new Clinica();
                clinica.cadastrarTutor("Ana", "99999-9999");

                persistencia.salvar(clinica, caminho);
                System.out.println("Clínica salva em: " + arquivo.getAbsolutePath());
            } else {
                if (!arquivo.exists()) {
                    System.out.println("Arquivo não encontrado: " + arquivo.getAbsolutePath());
                    System.out.println("Execute primeiro o teste com o argumento salvar.");
                    return;
                }
                if (arquivo.length() == 0) {
                    System.out.println("O arquivo está vazio e ainda não contém uma clínica: " + arquivo.getAbsolutePath());
                    return;
                }
                Clinica clinica = persistencia.carregar(caminho);

                System.out.println("Tutores carregados:");
                for (Tutor tutor : clinica.listarTutores()) {
                    System.out.println(tutor.getId() + " - " + tutor.getNome());
                }

                clinica.cadastrarTutor("Bruno", "88888-8888");
                Tutor novo = clinica.listarTutores().get(1);
                System.out.println("Novo tutor: " + novo.getId() + " - " + novo.getNome());
            }
        } catch (Exception e) {
            System.out.println("Falha no teste: " + e.getMessage());
        }
    }
}
