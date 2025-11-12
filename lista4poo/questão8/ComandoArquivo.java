package lista4poo.questão8;

interface IComando {
    void executar(String[] parametros);
}

class ComandoRede implements IComando {
    @Override
    public void executar(String[] parametros) {
        System.out.println("Executando Comando de Rede...");
    }
}

public class ComandoArquivo implements IComando {
    @Override
    public void executar(String[] parametros) {
        System.out.println("Executando Comando de Arquivo...");
    }
}

