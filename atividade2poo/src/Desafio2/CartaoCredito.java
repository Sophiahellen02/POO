package Desafio2;

public class CartaoCredito implements ProcessadorPagamento{
    private double limiteCredito;

    public CartaoCredito(double limiteCredito){
        this.limiteCredito = limiteCredito;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    @Override
    public boolean processar(double valor){
        if(valor <= limiteCredito){
            System.out.println("Pagamento de R$" + valor + " processado com cartão de crédito.");
            return true;
        } else{
            System.out.println("Pagamento de R$" + valor + " recusado. Limite de crédito insuficiente.");
            return false;
        }
    }
}