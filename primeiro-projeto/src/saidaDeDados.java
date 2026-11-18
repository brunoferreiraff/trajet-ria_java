import java.util.Scanner;

public class saidaDeDados {
    public static void main (String [] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o seu nome: ");
        String variavel3 = scanner.nextLine();


        Scanner scaner = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();

    System.out.println(" O " + variavel3 + " tem " + idade + " anos");
    }
}

