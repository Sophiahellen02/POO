package Desafio2;

public class Pix implements ProcessadorPagamento{
    @Override
    public boolean processar(double valor){
        System.out.println("Pagamento de R$" + valor + " processado via Pix.");
        return true;
    }
}