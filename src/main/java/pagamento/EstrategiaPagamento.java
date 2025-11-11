package pagamento;

//a operação comum que todos os algoritmos de pagamento devem implementar

public interface EstrategiaPagamento {

     //Realiza o pagamento de um determinado valor.

    void pagar(double valor);
}