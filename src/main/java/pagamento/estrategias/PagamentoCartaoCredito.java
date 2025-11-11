package pagamento.estrategias;

import pagamento.EstrategiaPagamento;

//Implementa o pagamento via Cartão de Crédito
public class PagamentoCartaoCredito implements EstrategiaPagamento {

    private String nome;
    private String numeroCartao;

    public PagamentoCartaoCredito(String nome, String numeroCartao) {
        this.nome = nome;
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void pagar(double valor) {
        // validação do cartão
        System.out.println("Pagamento de R$ " + String.format("%.2f", valor) +
                " realizado com Cartão de Crédito.");
        System.out.println("Titular: " + nome + ", Cartão: " +
                numeroCartao.substring(0, 4) + "....");
    }
}