//clarissa gomes donato
import java.util.Scanner;

public class lista2exc4 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double a, b;

        System.out.print("Digite o primeiro número: ");
        a = entrada.nextDouble();

        System.out.print("Digite o segundo número: ");
        b = entrada.nextDouble();

        if (a > b) {
            System.out.println(a + " , " + b);
        } else {
            System.out.println(b + " , " + a);
        }

        entrada.close();
    }
}
