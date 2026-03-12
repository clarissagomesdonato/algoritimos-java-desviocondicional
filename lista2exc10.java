//clarissa gomes donato
import java.util.Scanner;

public class lista2exc10 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int a, b, c;

        System.out.print("Digite o primeiro número: ");
        a = entrada.nextInt();

        System.out.print("Digite o segundo número: ");
        b = entrada.nextInt();

        System.out.print("Digite o terceiro número: ");
        c = entrada.nextInt();

        if (a == b && b == c) {
            System.out.println("Os números são iguais");
        } else {

            int maior = a;

            if (b > maior) {
                maior = b;
            }

            if (c > maior) {
                maior = c;
            }

            System.out.println("Maior número: " + maior);
        }

        entrada.close();
    }
}
