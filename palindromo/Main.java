import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<Character> pilha = new Stack<>();
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite a palavra: ");
        String palavra = sc.nextLine();
        
        for(int i = 0; i < palavra.length(); i++) {
            pilha.push(palavra.charAt(i));
        }
        
        String palavraInvertida = "";
        
        while (!pilha.isEmpty()) {
            palavraInvertida += pilha.pop();
        }
        
        if (palavra.equals(palavraInvertida)) {
            System.out.println("É palíndromo!");
        } else {
            System.out.println("Não é palíndromo.");
        }
    }
}