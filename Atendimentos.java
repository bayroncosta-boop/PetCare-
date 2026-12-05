import java.time.LocalDateTime;
import java.util.Iterator;
public class Atendimentos {
    private int id;
    private Animal animal;
    private Profissional profissional;
    private Servico servico;
    private String sala;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private String status;
    private String observacoes;
    private int diasInternacao;
    private double custoMateriais;
    private double horasCirurgia;
    private double valorFinal;

    public Atendimentos(int id, Animal animal, Profissional profissional, Servico servico, String sala, LocalDateTime inicio, LocalDateTime fim){
        this.id = id;
        this.animal = animal;
        this.profissional = profissional;
        this.servico = servico;
        this.sala = sala;
        this.inicio = inicio;
        this.fim = fim;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public void setFim(LocalDateTime fim) {
        this.fim = fim;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public int getDiasInternacao() {
        return diasInternacao;
    }

    public void setDiasInternacao(int diasInternacao) {
        this.diasInternacao = diasInternacao;
    }

    public double getCustoMateriais() {
        return custoMateriais;
    }

    public void setCustoMateriais(double custoMateriais) {
        this.custoMateriais = custoMateriais;
    }

    public double getHorasCirurgia() {
        return horasCirurgia;
    }

    public void setHorasCirurgia(double horasCirurgia) {
        this.horasCirurgia = horasCirurgia;
    }

    public double getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }

    public double calcularValor(){
        
    }    
}
