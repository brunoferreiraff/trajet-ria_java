public class Casa {
    public static void main (String []args) {

        //criando o objeto
        ConstroiCasa casa = new ConstroiCasa();


        // inicializando os atributos
        casa.numeroBanheiros = 2;
        casa.numeroQuartos = 2;
        casa.metragem = 70;
        casa.cor = "cinza";
        casa.material = "cimento";

        casa.construir();

        casa.pintar();


        ConstroiCasa casaDoVizinho = new ConstroiCasa();
        casaDoVizinho.numeroBanheiros = 22;
        casaDoVizinho.numeroQuartos = 1;
        casaDoVizinho.metragem = 20;
        casaDoVizinho.cor = "amarelo";
        casaDoVizinho.material = "madeira";

        casaDoVizinho.construir();

        casaDoVizinho.pintar();
    }
}
