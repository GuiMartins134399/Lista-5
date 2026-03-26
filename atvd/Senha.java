import java.util.Scanner;

public class Senha {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int senhaCorreta = 1234;
        int tentativas = 0;
        int senhaDigitada = 0;

        while (tentativas < 3 && senhaDigitada != senhaCorreta) {
            System.out.print("Senha: ");
            senhaDigitada = scanner.nextInt();
            tentativas++;
        }

        if (senhaDigitada == senhaCorreta) {
            System.out.println("Acesso permitido");
        } else {
            System.out.println("Acesso bloqueado");
        }

        scanner.close();
    }
}