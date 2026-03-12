//clarissa gomes donato
import java.util.Scanner;

public class desafioVoto {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int idade;

        System.out.print("Digite sua idade: ");
        idade = entrada.nextInt();

        if (idade < 16) {
            System.out.println("Não pode votar");
        } else if (idade < 18 || idade >= 70) {
            System.out.println("Voto opcional");
        } else {
            System.out.println("Voto obrigatório");
        }

        entrada.close();
    }
}

