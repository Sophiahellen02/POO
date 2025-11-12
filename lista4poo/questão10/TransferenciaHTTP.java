package lista4poo.questão10;

interface ITransferencia {
    void iniciarDownload(int tamanhoTotal);
}

public class TransferenciaHTTP implements ITransferencia {
    @Override
    public void iniciarDownload(int tamanhoTotal) {
        int bytesRecebidos = 0;
        boolean continuar = true;

        System.out.println("Iniciando download...");
        while (bytesRecebidos < tamanhoTotal && continuar) {
            bytesRecebidos++;
            int porcentagem = (int)((bytesRecebidos * 100.0) / tamanhoTotal);
            System.out.println("Progresso: " + porcentagem + "%");

            if (porcentagem >= 50) {
                continuar = false;
                System.out.println("Download Pausado Automaticamente!");
            }
        }

        if (bytesRecebidos >= tamanhoTotal)
            System.out.println("Download Completo!");
        else
            System.out.println("Download Pausado/Interrompido.");
    }
}

