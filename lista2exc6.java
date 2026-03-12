//clarissa gomes donato
import java.util.Scanner;

public class lista2exc6 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double altura, pesoIdeal;
        char sexo;

        System.out.print("Digite sua altura: ");
        altura = entrada.nextDouble();

        System.out.print("Digite seu sexo (M/F): ");
        sexo = entrada.next().charAt(0);

        if (sexo == 'M' || sexo == 'm') {
            pesoIdeal = (72.7 * altura) - 58;
        } else {
            pesoIdeal = (62.1 * altura) - 44.7;
        }

        System.out.println("Peso ideal: " + pesoIdeal);

        entrada.close();
    }
}
