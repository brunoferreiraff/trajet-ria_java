import java.util.Locale;

public class OperadoreAritmeticos {
    public static void main(String[] args) {
    double preco = 15.50;
    double media = 2.20;
    double acucar = 1.00;

    double somaTotal = preco + media + acucar;
    String teste = "O valor total da lista de compras foi de = ";
    String nome2 = "Matheus";

    // Os nomes teste e nome2 são iguais?

        boolean saoIguais = teste.equals(nome2);

    int tamanhoString = teste.length();

    String teste2 = teste.toUpperCase(Locale.ROOT);


        System.out.println(teste + somaTotal);
        System.out.println(tamanhoString + " caracteres");
        System.out.println("Os nomes são iguais? " + saoIguais);
        System.out.println(teste2);
        System.out.println("Resultado: " + (3*5));
    }
}
