package lista4poo.questão8;

public class Main {
    public static void main(String[] args) {
        IComando[] comandos = {
            new ComandoRede(),
            new ComandoArquivo()
        };

        for (IComando c : comandos) {
            c.executar(new String[]{});
        }
    }
}

