//clarissa gomes donato
import java.util.Scanner;

public class lista2exc13 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double a, b, resultado;
        char op;

        System.out.print("Digite o primeiro número: ");
        a = entrada.nextDouble();

        System.out.print("Digite o segundo número: ");
        b = entrada.nextDouble();

        System.out.print("Digite a operação (+ - * /): ");
        op = entrada.next().charAt(0);

        if (op == '+') {
            resultado = a + b;
            System.out.println("Resultado: " + resultado);
        } else if (op == '-') {
            resultado = a - b;
            System.out.println("Resultado: " + resultado);
        } else if (op == '*') {
            resultado = a * b;
            System.out.println("Resultado: " + resultado);
        } else if (op == '/') {

            if (b <= 0) {
                System.out.println("Impossível dividir");
            } else {
                resultado = a / b;
                System.out.println("Resultado: " + resultado);
            }

        } else {
            System.out.println("Sinal inválido");
        }

        entrada.close();
    }
}

