public class switchCase {
    public static void main (String [] args) {
        int diaDaSemana = 9;

        switch (diaDaSemana) {
            case 1:
                System.out.println("Hoje é segunda!");
                break;

            case 2:
                System.out.println("Hoje é terça!");
                break;

            case 3:
                System.out.println("Hoje é quarta!");
                break;

            default:
                System.out.println("É feriado, não abre");
        }
    }
}
