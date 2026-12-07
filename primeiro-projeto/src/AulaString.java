public class AulaString {
    public static void main(String [] args){
        String[] frutas = {"maça", "pera", "laranja"};
        System.out.println(frutas[2]);


        double[] salarios = new double[6];
        salarios[0] = 100.00;
        salarios[2] = 600.00;
        salarios[3] = 700.00;
        salarios[4] = 800.00;
        salarios[5] = 900.00;




        System.out.println(salarios[2]);
//iteração sobre o array
        // ir passando por cada posição do array: salario.length

        for(int posicao = 0; posicao < salarios.length; posicao++ ){
            System.out.println("Salarios: " + salarios[posicao]);
        }
        for(double salario : salarios) {
            System.out.println("Imprima os salarios: " + salario);
        }


        salarios[3] = 300;
        salarios[4] = 300;
        salarios[5] = 300;

        for(double salario : salarios) {
            System.out.println("Imprima os novos salarios: " + salario);
        }

    }
}
