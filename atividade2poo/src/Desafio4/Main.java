package Desafio4;

public class Main {
    public static void main(String[] args) {
        CaixaDeSom caixa = new CaixaDeSom();
        Projetor projetor = new Projetor();
        SmartTV smartTV = new SmartTV();

        SalaDeMidia sala = new SalaDeMidia();

        System.out.println("=== Sessões de Mídia ===\n");

        sala.iniciarSessaoDeMusica(caixa, "Imagine - John Lennon");
        sala.iniciarSessaoDeFilme(projetor, "Interestelar");
        sala.iniciarSessaoDeMusica(smartTV, "Bohemian Rhapsody - Queen");
        sala.iniciarSessaoDeFilme(smartTV, "Matrix");
    }
}
