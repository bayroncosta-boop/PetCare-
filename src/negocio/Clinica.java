package negocio;

import modelo.Animal;
import modelo.Atendimento;
import modelo.Profissional;
import modelo.RegistroVacinal;
import modelo.Tutor;
import modelo.Vacina;
import servico.Servico;
import servico.Vacinacao;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import java.io.Serializable;

public class Clinica implements Serializable {
     private static final long serialVersionUID = 1L;

     private List<Tutor> tutores = new ArrayList<>();
     private List<Animal> animais = new ArrayList<>();
     private List<Profissional> profissionais = new ArrayList<>();
     private List<Servico> servicos = new ArrayList<>();
     private List<Vacina> vacinas = new ArrayList<>();
     private List<RegistroVacinal> registrosVacinais = new ArrayList<>();
     private List<Atendimento> atendimentos = new ArrayList<>();

     public void cadastrarTutor(String nome, String telefone){
          tutores.add(new Tutor(nome, telefone));
     }
     public void cadastrarProfissional(String nome, List<String> habilitacoes) {
          Profissional profissional = new Profissional(nome);

          for (String habilitacao : habilitacoes) {
               profissional.setHabilitacoes(habilitacao);
          }

          profissionais.add(profissional);
     }
     public Tutor consultarTutor(int id) {
          for (Tutor tutor : tutores) {
               if (tutor.getId() == id) {
                    return tutor;
               }
          }

          return null;
     }
     public void removerTutor(int id){
          // O tutor deve estar cadastrado na clínica.
          // O tutor não pode possuir nenhum animal cadastrado.
          // O tutor não pode possuir débitos pendentes.
          Tutor tutor =  consultarTutor(id);
          if (tutor == null){
               throw new IllegalArgumentException("Tutor não encontrado.");
          }
          if (!tutor.getAnimais().isEmpty()) {
              throw new IllegalStateException("Tutor possui animais cadastrados");
          }

          if (consultarDebitos(tutor) > 0) {
               throw new IllegalStateException("Tutor possui débitos pendentes.");
               
          }

          tutores.remove(tutor);
     }
     public void cadastrarAnimal(String nome, String especie, String porte, int idTutor) {
          Tutor tutor = consultarTutor(idTutor);

          if (tutor == null) {
               throw new IllegalArgumentException("Tutor não encontrado.");
          }

          Animal animal = new Animal(nome, especie, porte, tutor);

          animais.add(animal);
          tutor.adicionarAnimal(animal);
     }
     public Animal consultarAnimal(int id){
          for (Animal animal: animais){
               if (animal.getId()==id){
                    return animal;
               }
          }
          return null;
     }
     public void cadastrarServico(Servico servico) {
          servicos.add(servico);
     }
     public void cadastrarVacina(Vacina vacina){
          vacinas.add(vacina);
     }
     public double consultarDebitos(Tutor tutor) {
          double total = 0;

          for (Atendimento atendimento : atendimentos) {
               if (atendimento.getAnimal().getTutor().equals(tutor)
                         && atendimento.getStatus().equals(Atendimento.REALIZADO)) {

                    if (atendimento.getPagamento() == null) {
                         total += atendimento.getValorFinal();
                    } else {
                         total += atendimento.getPagamento().calcularSaldoDevedor();
                    }
               }
          }

          return total;
     }

     public Atendimento agendar(Animal animal, Profissional profissional, Servico servico, String sala, LocalDateTime inicio, LocalDateTime fim){
          return criarAgendamento(animal, profissional, servico, sala, inicio, fim, null);
     }

     private Atendimento criarAgendamento(Animal animal, Profissional profissional, Servico servico, String sala, LocalDateTime inicio, LocalDateTime fim, Atendimento origem) {
          if (!animais.contains(animal)) {
          throw new IllegalArgumentException("Animal não cadastrado.");
          }

          if (!profissionais.contains(profissional)) {
          throw new IllegalArgumentException("Profissional não cadastrado.");
          }

          if (!servicos.contains(servico)) {
          throw new IllegalArgumentException("Serviço não cadastrado.");
          }
          Atendimento atendimento = new Atendimento(animal, profissional, servico, sala, inicio, fim, this, origem);
     
          if (!servico.verificarCompatibilidade(animal)) {
               throw new IllegalArgumentException("Serviço incompatível com a espécie.");
          }
          if (!profissional.podeRealizar(servico)) {
               throw new IllegalArgumentException("Profissional não habilitado.");
          }
          verificarDisponibilidade(atendimento, inicio, fim);
          atendimentos.add(atendimento);
          return atendimento;
     }

     public Atendimento agendarRetorno(int idOrigem, Profissional profissional, Servico servico,
               String sala, LocalDateTime inicio, LocalDateTime fim) {
          Atendimento origem = getAtendimento(idOrigem);
          if (origem == null || !origem.getStatus().equals(Atendimento.REALIZADO)) {
               throw new IllegalArgumentException("O atendimento de origem deve existir e estar realizado.");
          }
          return criarAgendamento(origem.getAnimal(), profissional, servico, sala, inicio, fim, origem);
     }

     public void validarReagendamento(Atendimento atendimento, LocalDateTime inicio, LocalDateTime fim) {
          if (!atendimentos.contains(atendimento) || !atendimento.getStatus().equals(Atendimento.AGENDADO)) {
               throw new IllegalStateException("Apenas atendimentos agendados da clínica podem ser alterados.");
          }
          verificarDisponibilidade(atendimento, inicio, fim);
     }
     private void verificarDisponibilidade(Atendimento novo, LocalDateTime inicio, LocalDateTime fim) {
          for (Atendimento atendimento : atendimentos) {

               if (atendimento == novo || atendimento.getStatus().equals(Atendimento.CANCELADO)) {
                    continue;
               }

               boolean conflitoHorario =
                    inicio.isBefore(atendimento.getFim()) &&
                    fim.isAfter(atendimento.getInicio());

               if (conflitoHorario) {

                    if (novo.getProfissional().getId() ==
                         atendimento.getProfissional().getId()) {
                         throw new IllegalStateException("Profissional ocupado nesse horário.");
                    }

                    if (novo.getSala().equals(atendimento.getSala())) {
                         throw new IllegalStateException("Sala ocupada nesse horário.");
                    }
               }
          }
     }

     public void cancelar(int id) {
          Atendimento atendimento = getAtendimento(id);

          if (atendimento == null) {
               throw new IllegalArgumentException("Atendimento não encontrado.");
          }

          atendimento.cancelar();
     }
     public Atendimento getAtendimento(int id) {
          for (Atendimento atendimento : atendimentos) {
               if (atendimento.getId() == id) {
                    return atendimento;
               }
          }

          return null;
     }
     public List<Atendimento> listarAtendimentos() {
      return new ArrayList<>(atendimentos);
     }
     public void registrarVacinacao(RegistroVacinal registro) {
          registrosVacinais.add(registro);
     }
     // atendimentos de determinado animal
     public List<Atendimento> consultarHistorico(Animal animal) {
          List<Atendimento> historico = new ArrayList<>();

          for (Atendimento atendimento : atendimentos) {
               if (atendimento.getAnimal().getId() == animal.getId()
                         && atendimento.getStatus().equals(Atendimento.REALIZADO)) {
                    historico.add(atendimento);
               }
          }

          return historico;
     }
     public List<RegistroVacinal> consultarHistoricoVacinal(Animal animal) {
          List<RegistroVacinal> historico = new ArrayList<>();

          for (RegistroVacinal registro : registrosVacinais) {
               if (registro.getAnimal().getId() == animal.getId()) {
                    historico.add(registro);
               }
          }

          return historico;
     }
     public List<RegistroVacinal> listarVacinasVencidas() {
          List<RegistroVacinal> vencidas = new ArrayList<>();

          for (RegistroVacinal registro : registrosVacinais) {
               if (registro.estaVencida() && !possuiRegistroMaisRecente(registro)) {
                    vencidas.add(registro);
               }
          }

          return vencidas;
     }
     public List<RegistroVacinal> listarVacinasAVencer(int dias) {
          if (dias < 0) {
           throw new IllegalArgumentException("Quantidade de dias inválida.");
          }
          List<RegistroVacinal> aVencer = new ArrayList<>();

          for (RegistroVacinal registro : registrosVacinais) {
               if (registro.estaAVencer(dias)  && !possuiRegistroMaisRecente(registro)) {
                    aVencer.add(registro);
               }
          }

          return aVencer;
     }
     public double calcularFaturamento(LocalDate inicio, LocalDate fim, Servico servico) {
          if (inicio == null || fim == null || inicio.isAfter(fim)) {
               throw new IllegalArgumentException("Período inválido.");
          }
          double total = 0;

          for (Atendimento atendimento : atendimentos) {
               LocalDate data = atendimento.getInicio().toLocalDate();

               if (atendimento.getStatus().equals(Atendimento.REALIZADO)
                         && !data.isBefore(inicio)
                         && !data.isAfter(fim)
                         && atendimento.getServico().getNome().equals(servico.getNome())) {

                    total += atendimento.getValorFinal();
               }
          }

          return total;
     }

     public List<Tutor> listarTutores() {
          return new ArrayList<>(tutores);
     }

     public List<Animal> listarAnimais() {
          return new ArrayList<>(animais);
     }

     public List<Profissional> listarProfissionais() {
          return new ArrayList<>(profissionais);
     }

     public List<Servico> listarServicos() {
          return new ArrayList<>(servicos);
     }

     public List<Vacina> listarVacinas() {
          return new ArrayList<>(vacinas);
     }

     public void realizarAtendimento(int id) {
          Atendimento atendimento = getAtendimento(id);

          if (atendimento == null) {
               throw new IllegalArgumentException("Atendimento não encontrado.");
          }

          atendimento.realizar();

          if (atendimento.getServico() instanceof Vacinacao) {
               Vacinacao vacinacao = (Vacinacao) atendimento.getServico();

               RegistroVacinal registro = new RegistroVacinal(
                         atendimento.getAnimal(),
                         vacinacao.getVacina(),
                         LocalDate.now()
                    );

                    registrarVacinacao(registro);
          }
     }
     public void registrarPagamento(int id, double valorPago,
        int quantidadeParcelas, String formaPagamento) {

          Atendimento atendimento = getAtendimento(id);

          if (atendimento == null) {
               throw new IllegalArgumentException("Atendimento não encontrado.");
          }

          atendimento.registrarPagamento(
               valorPago, quantidadeParcelas, formaPagamento
          );
     }
     public void pagarParcela(int id, double valor) {
          Atendimento atendimento = getAtendimento(id);

          if (atendimento == null) {
               throw new IllegalArgumentException("Atendimento não encontrado.");
          }

          atendimento.pagarParcela(valor);
     }
     private boolean possuiRegistroMaisRecente(RegistroVacinal registro) {
          for (RegistroVacinal outro : registrosVacinais) {

               if (outro.getAnimal().getId() == registro.getAnimal().getId()
                         && outro.getVacina().getNome().equals(registro.getVacina().getNome())
                         && outro.getDataAplicacao().isAfter(registro.getDataAplicacao())) {

                    return true;
               }
          }

          return false;
     }
     public void atualizarContadores() {
          for (Animal animal : animais) {
               Animal.atualizarProximoId(animal.getId());
          }

          for (Tutor tutor : tutores) {
               Tutor.atualizarProximoId(tutor.getId());
          }

          for (Profissional profissional : profissionais) {
               Profissional.atualizarProximoId(profissional.getId());
          }

          for (Atendimento atendimento : atendimentos) {
               Atendimento.atualizarProximoId(atendimento.getId());
          }
     }
}
