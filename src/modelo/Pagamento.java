package modelo;
import java.io.Serializable;

public class Pagamento  implements Serializable{
     private static final long serialVersionUID = 1L;
     
     private double valorTotal;
     private double valorPago;
     private int quantidadeParcelas;
     private String formaPagamento;
     private static final double VALOR_MINIMO_PARCELAMENTO = 100.0;


     

     public Pagamento(double valorTotal, double valorPago, String formaPagamento) {
          this(valorTotal, valorPago, 1, formaPagamento);
     }

     public Pagamento(double valorTotal, double valorPago, int quantidadeParcelas, String formaPagamento) {
          if (!Double.isFinite(valorTotal) || !Double.isFinite(valorPago)
                    || valorTotal < 0 || valorPago < 0 || quantidadeParcelas < 1) {
               throw new IllegalArgumentException("Valores não podem ser negativos e deve haver pelo menos uma parcela.");
          }
          if (valorPago > valorTotal) {
               throw new IllegalArgumentException("Valor pago superior ao total devido.");
          }
          if (quantidadeParcelas == 1 && valorPago != valorTotal) {
               throw new IllegalArgumentException("O pagamento à vista deve quitar o valor total.");
          }
          if (quantidadeParcelas > 1 && valorTotal < VALOR_MINIMO_PARCELAMENTO) {
               throw new IllegalArgumentException("Valor abaixo do mínimo para parcelamento.");
          }
          this.valorTotal = valorTotal;
          this.valorPago = valorPago;
          this.quantidadeParcelas = quantidadeParcelas;
          this.formaPagamento = formaPagamento;
     }

     // veirifica se o parelamento é permitido
     public boolean verificarParcelamento() {
          return quantidadeParcelas == 1 || valorTotal >= VALOR_MINIMO_PARCELAMENTO;
     }

     public double calcularValorParcela() {
          return valorTotal / quantidadeParcelas;
     }

     public double calcularSaldoDevedor() {
          return Math.max(0, valorTotal - valorPago);
     }

     public boolean estaQuitado() {
          return valorPago >= valorTotal;
     }
     public String getFormaPagamento() {
          return formaPagamento;
     }
     public int getQuantidadeParcelas() {
          return quantidadeParcelas;
     }
     public void registrarPagamento(double valor) {
          if (!Double.isFinite(valor) || valor <= 0) {
               throw new IllegalArgumentException("Valor inválido.");
          }

          if (valor > calcularSaldoDevedor()) {
               throw new IllegalArgumentException("Valor superior ao saldo devedor.");
          }

          this.valorPago += valor;
     }
}
