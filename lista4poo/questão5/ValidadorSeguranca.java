package lista4poo.questão5;

abstract class ValidadorBase {
    public boolean validarFormato(String s) {
        return true;
    }

    public abstract void validarAcesso(String senha);
}

public class ValidadorSeguranca extends ValidadorBase {
    @Override
    public void validarAcesso(String senha) {
        if (senha != null && senha.length() >= 8 && senha.contains("A")) {
            System.out.println("Acesso OK");
        } else {
            System.out.println("Acesso Negado");
        }
    }
}

