
import java.time.LocalDateTime;

public class Atendimento {

    public static final String AGENDADO = "AGENDADO";
    public static final String REALIZADO = "REALIZADO";
    public static final String CANCELADO = "CANCELADO";

    private int id;
    private Animal animal;
    private Profissional profissional;
    private Servico servico;
    private Pagamento pagamento;
    private String sala;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private String status = AGENDADO;
    private String observacoes = "";
    private String procedimentos = "";
    private int diasInternacao;
    private double custoMateriais;
    private double horasCirurgia;
    private double valorFinal;

    // Construtor
    public Atendimento(int id, Animal animal, Profissional profissional,
            Servico servico, String sala,
            LocalDateTime inicio, LocalDateTime fim) {

        if (animal == null)
            throw new IllegalArgumentException("Atendimento " + id + ": falta o animal.");

        if (profissional == null)
            throw new IllegalArgumentException("Atendimento " + id + ": falta o profissional.");

        if (servico == null)
            throw new IllegalArgumentException("Atendimento " + id + ": falta o serviço.");

        if (sala == null || sala.isBlank())
            throw new IllegalArgumentException("Atendimento " + id + ": informe a sala.");

        validarPeriodo(id, inicio, fim);

        this.id = id;
        this.animal = animal;
        this.profissional = profissional;
        this.servico = servico;
        this.inicio = inicio;
        this.fim = fim;
        this.sala = sala;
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

    // Getters dos status
    public static String getAgendado() {
        return AGENDADO;
    }

    public static String getRealizado() {
        return REALIZADO;
    }

    public static String getCancelado() {
        return CANCELADO;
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

    public String getObservacoes() {
        return observacoes;
    }

    public String getProcedimentos() {
        return procedimentos;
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
        this.inicio = inicio;
        this.fim = fim;
    }

    public void setSala(String sala) {
        if (sala == null || sala.isBlank()) {
            throw new IllegalArgumentException("Atendimento " + id + ": informe a sala.");
        }

        this.sala = sala;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = (observacoes == null) ? "" : observacoes;
    }

    public void setProcedimentos(String procedimentos) {
        this.procedimentos = (procedimentos == null) ? "" : procedimentos;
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
        valorFinal = servico.calcularValor(
                animal,
                diasInternacao,
                custoMateriais,
                horasCirurgia);

        return valorFinal;
    }

    // Realizar atendimento
    public void realizar() {
        if (!status.equals(AGENDADO)) {
            throw new IllegalStateException("Atendimento " + id + ": não está agendado.");
        }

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
    public void registrarPagamento(Pagamento pagamento) {
        if (pagamento == null) {
            throw new IllegalArgumentException("Atendimento " + id + ": pagamento inválido.");
        }

        this.pagamento = pagamento;
    }
}
