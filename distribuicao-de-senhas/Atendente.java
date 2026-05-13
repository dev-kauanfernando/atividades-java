import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class Atendente {
    public static void main(String[] args) {
        Queue<Senha> filaPrioridade = new LinkedList<>();
        Queue<Senha> filaNormal = new LinkedList<>();
        Random r = new Random();
        int pessoas = 10;
        
        for (int i = 0; i < pessoas; i++) {
            if (r.nextBoolean()) {
                filaPrioridade.add(new Senha(i + 1, "P"));
            } else {
                filaNormal.add(new Senha(i + 1, "N"));
            }
        }
        
        int contadorPrioridade = 0;
        while (pessoas > 0) {
            if (contadorPrioridade < 3 && !filaPrioridade.isEmpty()) {
                Senha sp = filaPrioridade.poll();
                System.out.println("Atendendo: " + sp);
                contadorPrioridade++;
            } else {
                if (!filaNormal.isEmpty()) {
                    Senha sn = filaNormal.poll();
                    System.out.println("Atendendo: " + sn);
                    contadorPrioridade = 0;
                } else {
                    break;
                }
            }
            pessoas--;
        }
    }
}