import java.util.Set;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Set<String> conjunto = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite a frase: ");
        String frase = sc.nextLine();
        String[] palavras = frase.split(" ");
        
        for (String p: palavras) {
            conjunto.add(p.toLowerCase());
        }
        System.out.println("N° de palavras não repetidas: " + conjunto.size());
    }
}