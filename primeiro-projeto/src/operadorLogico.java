public class operadorLogico {
    public static void main (String[] args) {
        boolean x = true;
        boolean y = false;

        x = false;


        System.out.println(x && y);
        System.out.println(!x);




        int idade = 30;

        if(idade > 18) {
            System.out.println("Você é maior de idade");
        } else {
            System.out.println("Você é menor de idade");
        }


        boolean estaChovendo = true;

        if(!estaChovendo) {
            System.out.println("Não está chovendo");
        } else {
            System.out.println("Está chovendo, vamos ficar em casa");
        }


        boolean temDinheiro = false;
        boolean temCartao = false;

        if(temDinheiro && temCartao) {
            System.out.println("Dá pra pedir um ifood");
        } else if(temDinheiro || temCartao){
            System.out.println("Dá pra pedir um ifood sim, tem dinheiro ou cartão");
        } else {
            System.out.println("Não tem nada");
        }

    }
}
