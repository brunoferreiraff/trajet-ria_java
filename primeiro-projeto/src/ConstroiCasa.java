public class ConstroiCasa {

    //Declarando os atributos
    int metragem;
    int numeroQuartos;
    int numeroBanheiros;
    String cor;
    String material;

    //declarando os métodos
    public void construir(){
        System.out.println("Metragem: " + metragem);
        System.out.println("numeroQuartos: " + numeroQuartos);
        System.out.println("numeroBanheiros: " + numeroBanheiros);
        System.out.println("Material: " + material);
    }

    public void pintar(){
        System.out.println("A casa foi pintada de : " + cor);

    }
}
