//clarissa gomes donato
import java.util.Scanner;

public class lista2exc11 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int idade;

        System.out.print("Digite a idade: ");
        idade = entrada.nextInt();

        if (idade >= 5 && idade <= 7) {
            System.out.println("Infantil A");
        } else if (idade <= 10) {
            System.out.println("Infantil B");
        } else if (idade <= 13) {
            System.out.println("Infantil C");
        } else if (idade <= 17) {
            System.out.println("Juvenil B");
        } else {
            System.out.println("Sênior");
        }

        entrada.close();
    }
}
