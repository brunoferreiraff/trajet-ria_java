public class operadorTernario {

    public static void main(String []args) {
        boolean temDinheiro = false;
        boolean temCartao = true;
        String mensagem = (temDinheiro || temCartao) ? "pede um ifood" : "Não tem dinheiro para ifood";
        System.out.println(mensagem);
        System.out.println(temCartao);
        System.out.println(temDinheiro);
    }
}
