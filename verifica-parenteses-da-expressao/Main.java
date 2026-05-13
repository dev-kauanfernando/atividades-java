import java.util.Stack;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Stack<Character> pilha = new Stack<>();
        Scanner sc = new Scanner(System.in);
        boolean ehCorreto = true;

        System.out.print("Digite a expressão: ");
        String expressao = sc.nextLine();

        for (int i = 0; i < expressao.length(); i++) {
            char c = expressao.charAt(i);

            if (c == '(') {
                pilha.push(c);
            } else if (c == ')') {
                if (pilha.isEmpty()) {
                    ehCorreto = false;
                    break;
                }
                pilha.pop();
            }
        }

        if (!pilha.isEmpty()) ehCorreto = false;

        if (ehCorreto) {
            System.out.println("CORRETA");
        } else {
            System.out.println("INCORRETA");
        }
    }
}