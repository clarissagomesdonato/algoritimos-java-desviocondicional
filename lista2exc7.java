//clarissa gomes donato
import java.util.Scanner;

public class lista2exc7 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double salario, bonus;
        int anos;

        System.out.print("Digite o salário: ");
        salario = entrada.nextDouble();

        System.out.print("Tempo de trabalho (anos): ");
        anos = entrada.nextInt();

        if (anos >= 5) {
            bonus = salario * 0.20;
        } else {
            bonus = salario * 0.10;
        }

        System.out.println("Bônus: " + bonus);

        entrada.close();
    }
}

