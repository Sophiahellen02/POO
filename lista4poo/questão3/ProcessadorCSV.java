package lista4poo.questão3;

interface IProcessadorDeDados {
    void processar(String[] dados);
}

public class ProcessadorCSV implements IProcessadorDeDados {
    @Override
    public void processar(String[] dados) {
        for (int i = 0; i < dados.length; i++) {
            System.out.println("Linha " + i + ": " + dados[i]);
        }
    }
}

