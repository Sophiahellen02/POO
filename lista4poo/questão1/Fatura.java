package lista4poo.questão1;

interface IImprimivel{
    void imprimir(int copias);
}

public class Fatura implements IImprimivel{
    @Override
    public void imprimir(int copias){
        if( copias > 5){
            System.out.println("Imprimindo " + copias + " copias em modo rascunho.");
        } else{
            System.out.println("Imprimindo " + copias + " copias em modo alta qualidade");
        }
    }
} 