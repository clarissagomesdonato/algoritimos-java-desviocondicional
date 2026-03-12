//clarissa gomes donato
import java.util.Scanner;

public class exc1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int numero;

        System.out.print("Digite um número inteiro: ");
        numero = entrada.nextInt();

        if (numero > 20) {
            int metade = numero / 2;
            System.out.println("A metade do número é: " + metade);
        }
    }
}
