package lista4poo.questão4;

interface IExecutavel {
    void executar();
}

abstract class TarefaBase {
    protected boolean concluida = false;

    public void marcarConcluida() {
        concluida = true;
        System.out.println("Tarefa concluída!");
    }
}

public class TarefaLonga extends TarefaBase implements IExecutavel {
    private String nome;

    public TarefaLonga(String nome) {
        this.nome = nome;
    }

    @Override
    public void executar() {
        int progresso = 0;
        System.out.println("Executando tarefa: " + nome);
        while (progresso < 100) {
            progresso += 20;
            System.out.println("Progresso: " + progresso + "%");
        }
        marcarConcluida();
    }
}
