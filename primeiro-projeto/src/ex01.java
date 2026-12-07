public class ex01 {
    public static void main (String []args){
        //crie um programa que receba dois números inteiros e mostra a soma deles:

        int num1 = 2;
        int num2 = 3;

        int soma = num1 + num2;
        System.out.println("Questão 1: A soma do num1, " + num1 + " mais o num2, " + num2 + " é igual a " + soma);

    // Receba 3 notas de um aluno e mostra a média final:

        String aluno = "Bruno";
        double nota1 = 2.3;
        double nota2 = 5.8;
        double nota3 = 7.9;

        double media = (nota1 + nota2 + nota3) / 3;
        System.out.println("Questão 2: A media do " + aluno + " foi de " + media);

    //receba a idade de uma pessoa em anos e mostra aproximadamente quantos dias ela viveu

        int idadeEmAnos = 33;
        int idadeEmDias = idadeEmAnos*365;
        System.out.println("Questão 3: O " + aluno + " viveu aproximadamente " + idadeEmDias);

    //Receba uma temperatura em Celcius e converta para Fahrenheit Celcius * 1.8

        double celcius = 33.5;
        double farenheit = celcius * 1.8;

        System.out.println("Questão 4: a temperatura em celcius é de : " + celcius + " e que em farenheit fica: " + farenheit);

    //Receba o valor que uma pessoa ganha por hora e a quantidade de horas trabalhadas no mês. Mostre o salário final
        double salarioHoras = 15.50;
        int horasTrabalhadas = 7;
        double salarioMensal = salarioHoras*horasTrabalhadas*22;

        System.out.println("Questão 5: O funcionário " + aluno + " recebe " +salarioHoras + " por cada hora trabalhada e ele trabalhou " +horasTrabalhadas + "horas portanto, seu salário mensal foi de " + salarioMensal);
    //Receba um número inteiro e mostre: Antecessor, ,número atual e sucessor

        int numero = 6;
        System.out.println("Questão 6: " + (numero - 1));
        System.out.println(numero);
        System.out.println(numero + 1);

    // 7. Receba a base e a altura de um retângulo e calcule a área.

        double base = 7.65;
        double altura = 4.50;
        double area = (base * altura) / 2;

        System.out.println("A area o triangulo é de : " + area);

    // 8. Receba um valor em metros e converta para centímetros.

        double metros = 2.43;
        double metrosEmCm = metros * 0.60;

        System.out.println(metros + "metros, em centimetros equivalem a :" + metrosEmCm);


        // 9. Receba o valor de um produto e a porcentagem de desconto. Mostre o valor final.

        double valor = 4.50;
        int desconto = 15;

        double valorComDesconto = valor * (desconto / 100);

        System.out.println("O produto com o desconto aplicado fica no valor de R$ " + valorComDesconto );


    // 10. Receba dois números e troque os valores entre eles.

    int a = 5;
    int b = 10;
    int c = b;

    System.out.println();

// 11. Um carro faz 12 km por litro. Receba uma distância e mostre quantos litros serão necessários.

    int consumo = 12;
    int distancia = 200;

    double consumoPorKm = (distancia / consumo);

    System.out.println("O carro precisa de " + consumoPorKm + "litros, para percorrer a distancia de " + distancia + " quilometros");

// 12. Receba um valor em reais e a cotação do dólar. Mostre quantos dólares podem ser comprados.

        double real = 250.00;
        double dolar = 4.54;

        double conversao = real / dolar;
        System.out.println("Questão 12: É possível comprar " + conversao + "dolares com a quantidade de " + real + " reais");

//13. Receba o salário fixo de um vendedor e o valor vendido no mês. O vendedor recebe 10% de comissão sobre as vendas. Mostre o salário

        int salarioFixo = 1500;
        int vendas = 5000;
        int salarioFinal = salarioFixo + ((vendas / 100) * 10);

        System.out.println("Questão 13: O Salario Fixo do vendedor é de R$ " + salarioFixo + "reais. E ele vendeu neste mês " + vendas + "reais. Portanto o seu salario final foi de R$ " + salarioFinal);

    // 14. Receba: peso e altura. Calcule o IMC.
    }
}
