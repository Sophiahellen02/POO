package Desafio2;

public class Boleto implements ProcessadorPagamento{
    @Override
    public boolean processar(double valor){
        System.out.println("Boleto de R$" + valor + " gerado. Aguardando pagamento");
        return true;
    }
}