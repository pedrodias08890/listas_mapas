import java.util.HashSet;

public class ExemploHashSet {
    public static void main(String[] args) {

        HashSet<String> moedas = new HashSet<>();
        moedas.add("Real Brasileiro");
        moedas.add("Dolar Americano");
        moedas.add("Real Digital");
        moedas.add("Bitcoin");
        moedas.add("Bitcoin");

        for(String moeda : moedas) {
            System.out.println(moeda);
        }
    }
}