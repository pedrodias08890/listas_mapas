import java.util.ArrayList;
import java.util.List;

public class ExemploArrayList {

    public static void main(String[] args) {

        List<Double> notas = new ArrayList<>();

        notas.add(4.6);
        notas.add(7.9);
        notas.add(7.5);
        notas.add(6.8);

        for(int i=0; i < notas.size(); i++) {
            System.out.println("Nota: " + notas.get(i));
        }
        //for(Tipo da Lista nome da variavel : nome da lista)
        for(Double nota : notas) {
            System.out.println("Notas for-each: " + nota);
        }
    }
}