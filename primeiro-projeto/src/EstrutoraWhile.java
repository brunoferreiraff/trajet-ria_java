public class EstrutoraWhile {
    public static void main (String []args){
        int contador = 0;
        while (contador < 7) {
            System.out.println("Contador:  " + contador);
                    contador ++;

            do{
                System.out.println("Está fazendo e depois verificando a condição do contador: " + contador);
                ++contador;
            } while(contador < 14);

        }

        for(int cont = 1; cont < 7; cont++){
            System.out.println("Este é o cont: " + cont);
        }

    }
}
