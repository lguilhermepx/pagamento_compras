package pagamento;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pagamento.estrategias.PagamentoCartaoCredito;
import pagamento.estrategias.PagamentoPix;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class PagamentoTeste {

    private CarrinhoDeCompras carrinho;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    // Delta para comparação de valores double
    private static final double DELTA = 0.001;

     //classe Mock (simulada), permite verificar se o CarrinhoDeCompras chamou o método 'pagar' corretamente, sem depender das estratégias concretas.

    private class MockEstrategiaPagamento implements EstrategiaPagamento {
        private boolean pagarFoiChamado = false;
        private double valorRecebido = 0;

        @Override
        public void pagar(double valor) {
            this.pagarFoiChamado = true;
            this.valorRecebido = valor;
        }

        public boolean foiChamado() {
            return pagarFoiChamado;
        }

        public double getValorRecebido() {
            return valorRecebido;
        }
    }


    @BeforeEach
    void setUp() {
        // Cria um novo carrinho antes de cada teste
        carrinho = new CarrinhoDeCompras();
        // Redireciona a saída do console
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        // Restaura a saída do console
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("Deve calcular o valor total do carrinho corretamente")
    void testeAdicionarItem_CalculaValorTotalCorretamente() {
        // Arrange
        carrinho.adicionarItem("Item 1", 100.50);
        carrinho.adicionarItem("Item 2", 50.00);

        // Act
        double valorTotal = carrinho.getValorTotal();

        // Assert
        assertEquals(150.50, valorTotal, DELTA, "O valor total do carrinho está incorreto.");
    }

    @Test
    @DisplayName("Deve chamar o método 'pagar' da estratégia fornecida (Teste com Mock)")
    void testeRealizarPagamento_ChamaEstrategiaCorretamente() {
        // Arrange
        carrinho.adicionarItem("Produto de Teste", 125.00);
        MockEstrategiaPagamento mock = new MockEstrategiaPagamento();

        // Act
        carrinho.realizarPagamento(mock);

        // Assert
        assertTrue(mock.foiChamado(), "O método pagar() da estratégia deveria ter sido chamado.");
        assertEquals(125.00, mock.getValorRecebido(), DELTA, "O valor passado para a estratégia está incorreto.");
    }

    @Test
    @DisplayName("Não deve chamar a estratégia se o carrinho estiver vazio")
    void testeRealizarPagamento_CarrinhoVazio() {
        // Arrange
        MockEstrategiaPagamento mock = new MockEstrategiaPagamento();

        // Act
        carrinho.realizarPagamento(mock);

        // Assert
        String saida = outContent.toString();
        assertFalse(mock.foiChamado(), "O método pagar() NÃO deveria ter sido chamado.");
        assertTrue(saida.contains("Carrinho vazio"), "Deveria exibir a mensagem de carrinho vazio.");
    }

    @Test
    @DisplayName("Deve pagar com Cartão de Crédito e imprimir a saída correta")
    void testePagamentoCartaoCredito_ImprimeSaidaCorreta() {
        // Arrange
        carrinho.adicionarItem("Notebook", 4500.00);
        EstrategiaPagamento cartao = new PagamentoCartaoCredito("Testador", "1111-2222");

        // Act
        carrinho.realizarPagamento(cartao);

        // Assert
        String saida = outContent.toString();
        assertTrue(saida.contains("realizado com Cartão de Crédito"), "A saída não contém a msg de Cartão.");
        assertTrue(saida.contains("4500,00"), "A saída não contém o valor correto.");
        assertTrue(saida.contains("Testador"), "A saída não contém o nome do titular.");
    }

    @Test
    @DisplayName("Deve pagar com PIX e imprimir a saída correta")
    void testePagamentoPix_ImprimeSaidaCorreta() {
        // Arrange
        carrinho.adicionarItem("Mouse", 150.75);
        EstrategiaPagamento pix = new PagamentoPix("email@teste.com");

        // Act
        carrinho.realizarPagamento(pix);

        // Assert
        String saida = outContent.toString();
        assertTrue(saida.contains("realizado via PIX"), "A saída não contém a msg de PIX.");
        assertTrue(saida.contains("150,75"), "A saída não contém o valor correto.");
        assertTrue(saida.contains("email@teste.com"), "A saída não contém a chave PIX.");
    }
}