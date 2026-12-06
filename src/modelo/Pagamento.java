package modelo;

public class Pagamento {
     private double valorTotal;
     private double valorPago;
     private int quantidadeParcelas;
     private String formaPagamento;
     private static final double VALOR_MINIMO_PARCELAMENTO = 100.0;

     public Pagamento(double valorTotal, double valorPago, String formaPagamento) {
          this(valorTotal, valorPago, 1, formaPagamento);
     }

     public Pagamento(double valorTotal, double valorPago, int quantidadeParcelas, String formaPagamento) {
          if (valorTotal < 0 || valorPago < 0 || quantidadeParcelas < 1) {
               throw new IllegalArgumentException("Valores não podem ser negativos e deve haver pelo menos uma parcela.");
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
