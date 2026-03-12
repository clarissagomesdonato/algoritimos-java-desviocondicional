//clarissa gomes donato

import java.util.Scanner;

public class lista2exc3 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int a, b;

        System.out.print("Digite o primeiro número: ");
        a = entrada.nextInt();

        System.out.print("Digite o segundo número: ");
        b = entrada.nextInt();

        if (a == b) {
            System.out.println("Números iguais");
        } else if (a > b) {
            System.out.println("Diferença: " + (a - b));
        } else {
            System.out.println("Diferença: " + (b - a));
        }

        entrada.close();
    }
}
