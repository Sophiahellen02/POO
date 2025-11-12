package Desafio2;

public class Checkout{
    public void finalizarCompra(ProcessadorPagamento metodo, double valorTotal){
        boolean sucesso = metodo.processar(valorTotal);

        if(sucesso){
            System.out.println("Transação concluída com sucesso.\n");
        } else{
            System.out.println("Falha na transação de pagamento.\n");
        }
    }   
}