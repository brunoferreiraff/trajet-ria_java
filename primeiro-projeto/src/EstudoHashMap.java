import java.util.HashMap;

public class EstudoHashMap {
    public static void main ( String [] args){
        HashMap<String, Double> notasAlunos = new HashMap<>();
        notasAlunos.put("Alice", 10.5);
        notasAlunos.put("Pedro", 10.0);
        notasAlunos.put("Bruno", 15.4);


        for(String aluno: notasAlunos.keySet()){
            double nota = notasAlunos.get(aluno);
            System.out.println("A nota do aluno " + aluno + "foi de " + nota);
        }

    }



}
