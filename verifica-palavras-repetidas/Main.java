import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> mapa = new HashMap<>();

        System.out.print("Digite a frase: ");
        String frase = sc.nextLine();
        String[] palavras = frase.split(" ");

        for (String p : palavras) {
            if (mapa.containsKey(p.toLowerCase())) {
                mapa.put(p.toLowerCase(), mapa.get(p.toLowerCase()) + 1);
            } else {
                mapa.put(p.toLowerCase(), 1);
            }
        }

        System.out.println("\nOcorrências:");
        for (String chave : mapa.keySet()) {
            System.out.println(chave + " → " + mapa.get(chave));
        }
    }
}