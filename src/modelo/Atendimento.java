
package modelo;

import servico.Servico;
import negocio.Clinica;


import java.time.LocalDateTime;

import java.io.Serializable;

public class Atendimento   implements Serializable{

    private static final long serialVersionUID = 1L;

    public static final String AGENDADO = "AGENDADO";
    public static final String REALIZADO = "REALIZADO";
    public static final String CANCELADO = "CANCELADO";

    private static int proximoId=1;

    private int id;
    private Animal animal;
    private Profissional profissional;
    private Servico servico;
    private Pagamento pagamento;
    private String sala;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private String status = AGENDADO;
    private String descricaoAtendimento = "";
    private int diasInternacao;
    private double custoMateriais;
    private double horasCirurgia;
    private double valorFinal;
    private Clinica clinica;
    private Atendimento atendimentoOrigem;

    // Construtor
    public Atendimento(Animal animal, Profissional profissional,
            Servico servico, String sala,
            LocalDateTime inicio, LocalDateTime fim) {
        this(animal, profissional, servico, sala, inicio, fim, null, null);
    }

    public Atendimento(Animal animal, Profissional profissional, Servico servico, String sala,
            LocalDateTime inicio, LocalDateTime fim, Clinica clinica, Atendimento atendimentoOrigem) {

        if (animal == null)
            throw new IllegalArgumentException("Atendimento " + id + ": falta o animal.");

        if (profissional == null)
            throw new IllegalArgumentException("Atendimento " + id + ": falta o profissional.");

        if (servico == null)
            throw new IllegalArgumentException("Atendimento " + id + ": falta o serviço.");

        if (sala == null || sala.isBlank())
            throw new IllegalArgumentException("Atendimento " + id + ": informe a sala.");

        this.id = proximoId++;
        validarPeriodo(id, inicio, fim);

        this.animal = animal;
        this.profissional = profissional;
        this.servico = servico;
        this.inicio = inicio;
        this.fim = fim;
        this.sala = sala;
        this.clinica = clinica;
        this.atendimentoOrigem = atendimentoOrigem;
    }

    // Validar período
    private static void validarPeriodo(int id2, LocalDateTime inicio2, LocalDateTime fim2) {

        if (inicio2 == null || fim2 == null) {
            throw new IllegalArgumentException("Atendimento " + id2 + ": informe início e fim.");
        }

        if (!fim2.isAfter(inicio2)) {
            throw new IllegalArgumentException("Atendimento " + id2 + ": o fim deve ser depois do início.");
        }
    }


    // Getters
    public int getId() {
        return id;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public Servico getServico() {
        return servico;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public String getSala() {
        return sala;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public String getStatus() {
        return status;
    }

    public String getDescricaoAtendimento() {
        return descricaoAtendimento;
    }

    public int getDiasInternacao() {
        return diasInternacao;
    }

    public double getCustoMateriais() {
        return custoMateriais;
    }

    public double getHorasCirurgia() {
        return horasCirurgia;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public Atendimento getAtendimentoOrigem() {
        return atendimentoOrigem;
    }

    // Resumo do atendimento
    @Override
    public String toString() {
        return "Atendimento{id=" + id
                + ", animal=" + animal.getId()
                + ", profissional=" + profissional.getId()
                + ", sala=" + sala
                + ", inicio=" + inicio
                + ", fim=" + fim
                + ", status=" + status
                + ", valorFinal=" + valorFinal + "}";
    }

    // Setters
    public void setPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        validarPeriodo(id, inicio, fim);
        if (clinica == null) {
            throw new IllegalStateException("Reagendamento disponível apenas para atendimentos da clínica.");
        }
        clinica.validarReagendamento(this, inicio, fim);
        this.inicio = inicio;
        this.fim = fim;
    }


    public void setDescricaoAtendimento(String descricaoAtendimento) {
        this.descricaoAtendimento = (descricaoAtendimento == null) ? "" : descricaoAtendimento;
    }

    public void setDiasInternacao(int diasInternacao) {
        if (diasInternacao < 0) {
            throw new IllegalArgumentException("Atendimento " + id + ": dias de internação negativos.");
        }

        this.diasInternacao = diasInternacao;
    }

    public void setCustoMateriais(double custoMateriais) {
        if (!Double.isFinite(custoMateriais) || custoMateriais < 0) {
            throw new IllegalArgumentException("Atendimento " + id + ": custo de materiais inválido.");
        }

        this.custoMateriais = custoMateriais;
    }

    public void setHorasCirurgia(double horasCirurgia) {
        if (!Double.isFinite(horasCirurgia) || horasCirurgia < 0) {
            throw new IllegalArgumentException("Atendimento " + id + ": horas de cirurgia inválidas.");
        }

        this.horasCirurgia = horasCirurgia;
    }

    // Calcular valor
    public double calcularValor() {
     return servico.calcularValor(this);
    }

    // Realizar atendimento
    public void realizar() {
        if (!status.equals(AGENDADO)) {
            throw new IllegalStateException("Atendimento " + id + ": não está agendado.");
        }
        this.valorFinal = calcularValor();
        status = REALIZADO;
    }

    // Cancelar atendimento
    public void cancelar() {
        if (!status.equals(AGENDADO)) {
            throw new IllegalStateException("Atendimento " + id + ": não pode ser cancelado.");
        }

        status = CANCELADO;
    }

    // Registrar pagamento
    public void registrarPagamento(double valorPago, int quantidadeParcelas, String formaPagamento) {
        if (!status.equals(REALIZADO)) {
            throw new IllegalStateException("Atendimento ainda não realizado.");
        }
        if (this.pagamento != null) {
            throw new IllegalStateException("Já existe um pagamento registrado.");
        }

        this.pagamento = new Pagamento(
            valorFinal,
            valorPago,
            quantidadeParcelas,
            formaPagamento
        );
    }
    public void pagarParcela(double valor) {
        if (pagamento == null) {
            throw new IllegalStateException("Nenhum pagamento registrado.");
        }

            pagamento.registrarPagamento(valor);
    }
    public static void atualizarProximoId(int idExistente) {
        proximoId = Math.max(proximoId, idExistente + 1);
    }
}
