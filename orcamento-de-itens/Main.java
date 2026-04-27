import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
  Scanner sc = new Scanner(System.in);
  List<ItemOrcamento> item = new ArrayList<>();
  
  void limparConsole() {
    System.out.println("\033[2J\033[H");
    System.out.flush();
  }
  
  void pausarConsole() {
    System.out.println("\nPressione Enter para continuar...");
    sc.nextLine();
  }
  
  int lerInteiro(String mensagem) {
    while (true) {
      System.out.print(mensagem);
      try {
        return Integer.parseInt(sc.nextLine());
      } catch (NumberFormatException e) {
        System.out.println("Digite somente números!!");
      }
    }
  }
  
  float lerFlutuante(String mensagem) {
    while (true) {
      System.out.print(mensagem);
      try {
        return Float.parseFloat(sc.nextLine());
      } catch (NumberFormatException e) {
        System.out.println("Digite somente números!!");
      }
    }
  }
  
  void adicionarItem() {
    System.out.println("### Adicionar Item ###\n");
    System.out.print("Histórico: ");
    String historico = sc.nextLine();
    
    float valor = lerFlutuante("Valor: ");
    
    item.add(new ItemOrcamento(historico, valor));
    System.out.println("Item adicionado com sucesso.");
  }
  
  void buscarItem() {
    System.out.println("### Buscar Item ###\n");
    System.out.print("Histórico: ");
    String historico = sc.nextLine();
    
    ItemOrcamento[] subItens = item.toArray(new ItemOrcamento[0]);
    ItemOrcamentoComplexo complexo = new ItemOrcamentoComplexo("", 0, subItens);
    
    ItemOrcamento encontrado = complexo.encontraItem(historico);
    
    if (encontrado == null) {
      System.out.println("Histórico '" + historico + "' não encontrado.");
      return;
    }
    System.out.println("Histórico: " + encontrado.getHistorico());
    System.out.println("Valor: " + encontrado.getValor());
  }
  
  void finalizarOrcamento() {
    ItemOrcamento[] subItens = item.toArray(new ItemOrcamento[0]);
    
    System.out.println("### Finalizar Orçamento ###\n");
    System.out.print("Histórico de Orçamento: ");
    String historico = sc.nextLine();
    
    ItemOrcamentoComplexo complexo = new ItemOrcamentoComplexo(historico, 0, subItens);
    
    System.out.println("\nValor final: " + complexo.getValor());
  }
  
  int menu() {
    System.out.println("### MENU ORÇAMENTO ###\n");
    System.out.println("1 - Adicionar item");
    System.out.println("2 - Buscar item");
    System.out.println("3 - Finalizar Orçamento\n");
    return lerInteiro("Escolha uma opção: ");
  }
  
  void executarMenu() {
    int op;
    do {
      op = menu();
      limparConsole();
      
      boolean devePausarConsole = true;
      switch (op) {
        case 1 -> adicionarItem();
        case 2 -> buscarItem();
        case 3 -> {
          finalizarOrcamento();
          System.exit(0);
        }
        default -> {
          System.out.println("Opção inválida!!");
          devePausarConsole = false;
        }
      }
      if (devePausarConsole) {
        pausarConsole();
        limparConsole();
      }
    } while (op != 0);
  }
  public static void main(String[] args) {
    new Main().executarMenu();
  }
}