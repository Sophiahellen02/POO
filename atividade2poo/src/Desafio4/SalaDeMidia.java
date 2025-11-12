package Desafio4;

public class SalaDeMidia {
    public void iniciarSessaoDeMusica(ReprodutorAudio dispositivo, String faixa) {
        System.out.println("Iniciando sessão de música...");
        dispositivo.tocarMusica(faixa);
        System.out.println("-----------------------");
    }

    public void iniciarSessaoDeFilme(ReprodutorVideo dispositivo, String filme) {
        System.out.println("Iniciando sessão de filme...");
        dispositivo.tocarVideo(filme);
        System.out.println("-----------------------");
    }
}
