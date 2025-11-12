package lista1java;

import java.util.Scanner;

public class Lista1java {
    
    // Nível 1 - Entrada, Processamento e Saída

    public static void questao1(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nQuantidade minima: ");
        int QuantidadeMinima = input.nextInt();

        System.out.print("Quantidade maxima: ");
        int QuantidadeMaxima = input.nextInt();

        double EstoqueMedio = (QuantidadeMinima + QuantidadeMaxima) / 2.0;

        System.out.printf("""
                \nDados Recebidos:
                    Quantidade minima: %d
                    Quantidade maxima: %d
                    Estoque medio: %.2f 
                """, QuantidadeMinima, QuantidadeMaxima, EstoqueMedio);
    }
    public static void questao2(){
        Scanner input = new Scanner(System.in);

        System.out.print("Digita a cotacao do dolar: ");
        double cotacaoDolar = input.nextDouble();

        System.out.print("Digite o valor em dolares: ");
        double  valorDolar = input.nextDouble();

        double valorReal = valorDolar * cotacaoDolar;

        System.out.printf("Valor em reais: R$ %.2f", valorReal);

    }
    public static void questao3(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nIdentificacao do vendedor: ");
        String vendedor = input.nextLine();

        System.out.print("Codigo da peça: ");
        int codigoPeca = input.nextInt();

        System.out.print("Preço unitario da peça: ");
        double precoPeca = input.nextDouble();

        System.out.print("Quantidade de peças vendidas: ");
        double quantidadePeca = input.nextDouble();

        double totalVenda = precoPeca * quantidadePeca;
        double comissao = totalVenda * 0.05;

        System.out.printf("""
                \nVendedor: %s
                Codigo da peça: %d
                Total da venda: R$ %.2f
                Comissao (5%%): R$ %.2f
                """, vendedor, codigoPeca, totalVenda, comissao);

    }
    public static void questao4(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite o valor de A: ");
        int a = input.nextInt();

        System.out.print("Digite o valor de B: ");
        int b = input.nextInt();

        System.out.print("Digite o valor de C: ");
        int c = input.nextInt();

        System.out.print("Digite o valor de D: ");
        int d = input.nextInt();

        System.out.println("\nResultados das SOMAS:");
        System.out.printf("A + B = %d\n", a + b);
        System.out.printf("A + C = %d\n", a + c);
        System.out.printf("A + D = %d\n", a + d);
        System.out.printf("B + C = %d\n", b + c);
        System.out.printf("B + D = %d\n", b + d);
        System.out.printf("C + D = %d\n", c + d);

        System.out.println("\nResultados das MULTIPLICAÇÕES:");
        System.out.printf("A * B = %d\n", a * b);
        System.out.printf("A * C = %d\n", a * c);
        System.out.printf("A * D = %d\n", a * d);
        System.out.printf("B * C = %d\n", b * c);
        System.out.printf("B * D = %d\n", b * d);
        System.out.printf("C * D = %d\n", c * d);
    }
    public static void questao5(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nTempo gasto na viagem (horas): ");
        double tempoGasto = input.nextDouble();

        System.out.print("Velocidade media (km/h): ");
        double velocidadeMedia = input.nextDouble();

        double distancia = tempoGasto * velocidadeMedia;
        double litrosGasto = distancia / 12.0;

        System.out.printf("""
                \nTempo gasto: %.2f horas
                Velocidade media: %.2f km/h
                Distancia: %.2f km
                Combustivel gasto: %.2f l
                """, tempoGasto, velocidadeMedia, distancia, litrosGasto);

    }
    public static void questao6(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite a temperatura em Calsius: ");
        double c = input.nextDouble();

        double f = (9 * c + 160) / 5.0;

        System.out.printf("A temperatura em Fahrenheit: %.2f ºF", f);
    }
    public static void questao7(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite a temperatura em Fahrenheit: ");
        double f = input.nextDouble();

        double c = (f - 32) * 5 / 9.0;

        System.out.printf("A temperatura em Celcius: %.2f °C", c);
    }
    public static void questao8(){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o valor do raio: ");
        double raio = input.nextDouble();

        System.out.print("Digite o valor da altura: ");
        double altura = input.nextDouble();

        double volume = 3.14159 * raio * raio * altura;

        System.out.printf("Volume da lata de oleo: %.2f", volume);
    }
    public static void questao9(){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = input.nextInt();

        System.out.print("Digite os meses: ");
        int meses = input.nextInt();

        System.out.print("Digite os dias: ");
        int dias = input.nextInt();

        int diasTotais = (idade * 365) + (meses * 30) + dias;

        System.out.printf("""
                Dados recebidos:
                    Idade: %d
                    Meses: %d
                    Dias: %d
                    Dias Totais: %d
                """, idade, meses, dias, diasTotais);
    }
    public static void questao10(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite um numero inteiro: ");
        int num1 = input.nextInt();

        System.out.print("Digite um numero inteiro: ");
        int num2 = input.nextInt();

        System.out.println("\nRelações de ordem: ");

        if (num1 == num2) {
            System.out.printf("\n%d e %d são iguais", num1, num2);
        } else {
            System.out.printf("\n%d e %d não são iguais", num1, num2);
        }

        if (num1 > num2){
            System.out.printf("\n%d é maior que %d", num1, num2);
        } else {
            System.out.printf("\n%d é menor que %d", num1, num2);
        }

        if (num1 >= num2){
            System.out.printf("\n%d é maior ou igual a %d", num1, num2);
        } else {
            System.out.printf("\n%d é menor ou igual a %d", num1, num2);
        }
    }

    // Nível 2 - Estruturas Condicionais

    public static void questao11(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite o valor de A: ");
        int a = input.nextInt();

        System.out.print("Digite o valor de B: ");
        int b = input.nextInt();

        System.out.printf("""
                Valor de A e B antes da troca: %d e %d
                Valor de A e B depois da troca: %d e %d
                """, a, b, b, a);
    }
    public static void questao12(){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um valor inteiro: ");
        int x = input.nextInt();

        if (x >= 0) {
            System.out.printf("O modulo de %d é: %d", x, x);
        } else {
            int y = x * (-1);
            System.out.printf("O modulo de %d é: %d", x, y);
        }
    }
    public static void questao13(){
        Scanner input = new Scanner(System.in);

        int[] valores = new int[5];

        for (int i = 0; i < 5; i++){
            System.out.printf("Digite %d valor: ", (i+1));
            valores[i] = input.nextInt();
        }

        System.out.print("\nEm ordem crescente: ");
        for (int i = 0; i < valores.length; i++){
            System.out.print(valores[i] + " ");
        }

        System.out.print("\nEm ordem decrescente: ");
        for (int i = valores.length - 1; i >= 0; i--){
            System.out.print(valores[i] + " ");
        }
    }
    public static void questao14(){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double num1 = input.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double num2 = input.nextDouble();

        if (num1 > num2){
            double diferenca = num1 - num2;
            System.out.printf("A diferenca do %.2f para %.2f é: %.2f", num1, num2, diferenca);
        } else {
            double diferenca1 = num2 - num1;
            System.out.printf("A diferenca do %.2f para o %.2f é: %.2f", num2, num1, diferenca1);
        }
    }
    public static void questao15(){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double nota1 = input.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = input.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double nota3 = input.nextDouble();

        System.out.print("Digite a quarta nota: ");
        double nota4 = input.nextDouble();

        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        if (media >=7){
            System.out.printf("Aprovado. Media %.2f", media);
        } else {
            System.out.print("Digite a nota da recuperacao: ");
            double recuperacao = input.nextDouble();

            double novaMedia = (media + recuperacao) / 2;

            if (novaMedia >= 7){
                System.out.printf("Aprovado na recuperacao. Media: %.2f",  novaMedia);
            } else {
                System.out.printf("Reprovado. Media: %.2f", novaMedia);
            }
        }
    }
    public static void questao16(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite o primeiro numero: ");
        int num1 = input.nextInt();

        System.out.print("Digite o segundo numero: ");
        int num2 = input.nextInt();

        if (num1 > num2){
            System.out.printf("""
                    \nMaior valor: %d
                    Menor valor: %d
                    """, num1, num2);
        } else if (num2 > num1){
            System.out.printf("""
                    \nMaior valor: %d
                    Menor valor: %d
                    """, num2, num1);
        }else{
            System.out.printf("\nOs valores são iguais.");
        }
    }
    public static void questao17(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite um numero: ");

        if (input.hasNextDouble()) {
            double num = input.nextDouble();

            if (num >= 0 && num <= 9) {
                System.out.println("Valor válido.");
            } else {
                System.out.println("Valor inválido.");
            }
        } else {
            System.out.println("Erro: entrada inválida.");
        }

    }
    public static void questao18(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite um código: ");
        int codigo = input.nextInt();

        switch (codigo) {
            case 1:
                System.out.println("Um");
                break;
            case 2:
                System.out.println("Dois");
                break;
            case 3:
                System.out.println("Três");
                break;
            default:
                System.out.println("Código inválido");
        }
    }
    public static void questao19(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite o lado A: ");
        double a = input.nextDouble();

        System.out.print("Digite o lado B: ");
        double b = input.nextDouble();

        System.out.print("Digite o lado C: ");
        double c = input.nextDouble();

        if (a < b + c && b < a + c && c < a + b) {
            if (a == b && b == c) {
                System.out.print("triângulo é equilátero.");
            } else if (a == b || a == c || b == c) {
                System.out.print("triângulo é isósceles");
            } else {
                System.out.println("Triângulo escaleno");
            }
        } else {
            System.out.println("Os lados fornecidos não formam um triângulo.");
        }
    }
    public static void questao20(){
        Scanner input = new Scanner(System.in);

        int a, b, c;
        do {
            System.out.print("\nDigite um valor para A: ");
            a = input.nextInt();
            if (a <= 0) {
                System.out.println("Valor inválido. Tente novamente.");
            }
        } while (a <= 0);

        do {
            System.out.print("Digite um valor para B: ");
            b = input.nextInt();
            if (b <= 0) {
                System.out.println("Valor inválido. Tente novamente.");
            }
        } while (b <= 0);

        do {
            System.out.print("Digite um valor  para C: ");
            c = input.nextInt();
            if (c <= 0) {
                System.out.println("Valor inválido. Tente novamente.");
            }
        } while (c <= 0);

        int menor = a;
        int maior = a;

        if (b < menor) {
            menor = b;
        }
        if (c < menor) {
            menor = c;
        }

        if (b > maior) {
            maior = b;
        }
        if (c > maior) {
            maior = c;
        }

        System.out.println("Menor valor multiplicado pelo maior: " + (menor * maior));
        System.out.println("Maior valor dividido pelo menor: " + ((double)maior / menor));
    }
    public static void questao21(){
        Scanner input = new Scanner(System.in);

        System.out.print("\nDigite um valor inteiro: ");
        int valor = input.nextInt();

        if (valor >= 0){
            System.out.printf("%d é positivo.", valor);
        } else{
            System.out.printf("%d é negativo.", valor);
        }
    }
    public static void questao22(){
        Scanner input = new Scanner(System.in);

        int a = 0;
        int b = 0;

        System.out.print("Digite um numero: ");
        int num =  input.nextInt();

        if (num >= 0){
            a = num;
        } else {
            b = num;
        }

        System.out.println("Valores armazenados: A = " + a + ", B = " + b);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o numero da questão (1 - 22): ");
        int questao = input.nextInt();

        switch (questao) {
            case 1 -> questao1();
            case 2 -> questao2();
            case 3 -> questao3();
            case 4 -> questao4();
            case 5 -> questao5();
            case 6 -> questao6();
            case 7 -> questao7();
            case 8 -> questao8();
            case 9 -> questao9();
            case 10 -> questao10();
            case 11 -> questao11();
            case 12 -> questao12();
            case 13 -> questao13();
            case 14 -> questao14();
            case 15 -> questao15();
            case 16 -> questao16();
            case 17 -> questao17();
            case 18 -> questao18();
            case 19 -> questao19();
            case 20 -> questao20();
            case 21 -> questao21();
            case 22 -> questao22();
            default -> System.out.println("Questao invalida!");
        }
    }
}