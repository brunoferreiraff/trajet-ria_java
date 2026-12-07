import java.util.ArrayList;
import java.util.List;

public class EstudoArrayList {
    public static void main (String [] args){
        List<String>listaDeCompras = new ArrayList<>();
        listaDeCompras.add("banana");
        listaDeCompras.add("Sabão em pó");
        listaDeCompras.add("macarrão");


        for(String i : listaDeCompras){
            System.out.println(i);
        }

        listaDeCompras.add(1, "caju");

        for(String i : listaDeCompras){
            System.out.println(i);
        }

        String item = listaDeCompras.get(3);
        System.out.println(item);
boolean vazia = listaDeCompras.isEmpty();

System.out.println(vazia);

int tamanho = listaDeCompras.size();
System.out.println(tamanho);


boolean contem = listaDeCompras.contains("Rice");
System.out.println(contem);

System.out.println(vazia);


listaDeCompras.forEach(produto -> System.out.println(produto));
}
    }