package pagamento;

// armazena os dados (itens, valor) e utiliza uma estratégia

public class CarrinhoDeCompras {

    private double valorTotal = 0;
    // poderia ter uma lista de itens

    public void adicionarItem(String item, double preco) {
        System.out.println("Adicionando item: " + item + " - R$ " + String.format("%.2f", preco));
        this.valorTotal += preco;
    }

    public double getValorTotal() {
        return this.valorTotal;
    }

    // o Carrinho não sabe qual é a forma de pagamento, ele recebe um objeto "EstrategiaPagamento" e simplesmente confia que ele sabe como se pagar.
    public void realizarPagamento(EstrategiaPagamento estrategia) {
        if (this.valorTotal <= 0) {
            System.out.println("Carrinho vazio. Nada a pagar.");
            return;
        }

        // delega a ação para o objeto de estratégia
        estrategia.pagar(this.valorTotal);
    }
}