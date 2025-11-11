package pagamento.estrategias;

import pagamento.EstrategiaPagamento;

//Implementa o pagamento via PIX
public class PagamentoPix implements EstrategiaPagamento {

    private String chavePix;

    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void pagar(double valor) {
        // geração de QR Code
        System.out.println("Pagamento de R$ " + String.format("%.2f", valor) +
                " realizado via PIX.");
        System.out.println("Chave utilizada: " + chavePix);
    }
}