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


    
    public Atendimento(int id, Animal animal, Profissional profissional, Servico servico,  String sala,LocalDateTime inicio, LocalDateTime fim) {
        if (animal == null)       throw new IllegalArgumentException("Atendimento " + id + ": falta o animal.");
        if (profissional == null) throw new IllegalArgumentException("Atendimento " + id + ": falta o profissional.");
        if (servico == null)      throw new IllegalArgumentException("Atendimento " + id + ": falta o serviço.");
        if (sala == null || sala.isBlank()) throw new IllegalArgumentException("Atendimento " + id + ": informe a sala.");
        validarPeriodo(id, inicio, fim);
        
        this.id = id;
        this.animal = animal;
        this.profissional = profissional;
        this.servico = servico;
        this.inicio = inicio;
        this.fim = fim;
        this.sala = sala; 
    }

    private static void validarPeriodo(int id2, LocalDateTime inicio2, LocalDateTime fim2) {
       if(inicio2 == null || fim2 == null){
            throw new IllegalArgumentException("Atendimento " + id2 + ": informe início e fim.");
       }
       if(!fim2.isAfter(inicio2)){
          throw new IllegalArgumentException("Atendimento " + id2 + ": o fim (" + fim2 + ") deve ser depois do início (" + inicio2 + ").");
       }
    }
    public static String getAgendado() {
        return AGENDADO;
    }

    public static String getRealizado() {
        return REALIZADO;
    }

    public static String getCancelado() {
        return CANCELADO;
    }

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
    @Override //Resumo do atendimento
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
    public void setDiasInternacao(int diasInternacao) {
        if (diasInternacao < 0) {
            throw new IllegalArgumentException("Atendimento " + id + ": dias de internação negativos (" + diasInternacao + ").");
        }
        this.diasInternacao = diasInternacao;
    }
    public void setCustoMateriais(double custoMateriais) {
        if (custoMateriais < 0) {
            throw new IllegalArgumentException("Atendimento " + id + ": custo de materiais negativo (" + custoMateriais + ").");
        }
        this.custoMateriais = custoMateriais;
    }
    public void setHorasCirurgia(double horasCirurgia) {
        if (horasCirurgia < 0) {
            throw new IllegalArgumentException("Atendimento " + id + ": horas de cirurgia negativas (" + horasCirurgia + ").");
        }
        this.horasCirurgia = horasCirurgia;
    }
    
}
