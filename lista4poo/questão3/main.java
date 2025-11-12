package lista4poo.questão3;

public class main {
    public static void main(String[] args) {
        String[] dados = {
            "nome, idade, cidade",
            "Alice, 30, Natal",
            "Bruno, 25, Mossoro",
            "Carla, 28, Assu"
        };

        IProcessadorDeDados proc = new ProcessadorCSV();
        proc.processar(dados);
    }
}

