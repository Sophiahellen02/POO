package lista4poo.questão5;

public class Main {
    public static void main(String[] args) {
        ValidadorSeguranca v = new ValidadorSeguranca();
        v.validarAcesso("abcA1234");
        v.validarAcesso("abcd1234");
        v.validarAcesso("A12");
    }
}

