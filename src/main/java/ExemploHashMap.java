import java.util.HashMap;
import java.util.Map;

public class ExemploHashMap {
    public static void main(String[] args) {

        HashMap<String, String> moedas = new HashMap<>();
        moedas.put("BRL", "Real Brasileiro");
        moedas.put("USD", "Dolar Americano");
        moedas.put("DREX", "Real Digital");
        moedas.put("BTC", "Bitcoin");
        moedas.put("BTC2", "Bitcoin");

        System.out.println(moedas.get("BRL"));

        for(Map.Entry<String, String> moeda : moedas.entrySet()) {
            System.out.println("Chave " + moeda.getKey() + ", Valor: " + moeda.getValue());
        }
    }
}