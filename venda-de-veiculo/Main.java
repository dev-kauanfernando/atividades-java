import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
  Scanner sc = new Scanner(System.in);
  List<AutomovelAVenda> carros = new ArrayList<>();
  List<MotocicletaAVenda> motos = new ArrayList<>();
  
  void limparConsole() {
    System.out.println("\033[2J\033[H");
    System.out.flush();
  }
  
  void pausarConsole() {
    System.out.println("\nPressione Enter para continuar...");
    sc.nextLine();
  }
  
  int lerInteiro(String input) {
    while (true) {
      System.out.print(input);
      try {
        return Integer.parseInt(sc.nextLine());
      } catch (NumberFormatException e) {
        System.out.println("Digite somente números!");
      }
    }
  }
  
  double lerFlutuante(String input) {
    while (true) {
      System.out.print(input);
      try {
        return Double.parseDouble(sc.nextLine());
      } catch (NumberFormatException e) {
        System.out.println("Digite somente números!");
      }
    }
  }
  
  void adicionarMoto() {
    System.out.println("===== Vender Moto =====\n");
    int ano = lerInteiro("Ano: ");
    double precoDeVenda = lerFlutuante("Preço: ");
    
    motos.add(new MotocicletaAVenda(ano, precoDeVenda));
    System.out.println("Moto adicionada a venda.");
  }
  
  void adicionarCarro() {
    System.out.println("===== Vender Carro =====\n");
    int ano = lerInteiro("Ano: ");
    double precoDeVenda = lerFlutuante("Preço: ");
    
    carros.add(new AutomovelAVenda(ano, precoDeVenda));
    System.out.println("Carro adicionado a venda.");
  }
  
  void exibirVeiculos() {
    List<VeiculoAVenda> veiculos = new ArrayList<>();
    veiculos.addAll(carros);
    veiculos.addAll(motos);
    
    System.out.println("===== Veículos a venda =====\n");
    
    if (veiculos.isEmpty()) {
      System.out.println("Sem veículos a venda.");
      return;
    }
    veiculos.forEach(v -> v.exibirDetalhes());
  }
  
  int menu() {
    System.out.println("===== Menu Venda =====\n");
    System.out.println("1 - Vender Moto");
    System.out.println("2 - Vender Carro");
    System.out.println("3 - Exibir veículos a venda");
    System.out.println("0 - Sair\n");
    return lerInteiro("Escolha uma opção: ");
  }
  
  void executarMenu() {
    int op;
    do {
      op = menu();
      limparConsole();
      
      boolean devePausarConsole = true;
      switch (op) {
        case 0 -> {
          System.out.println("Encerrando...");
          System.exit(0);
        }
        case 1 -> adicionarMoto();
        case 2 -> adicionarCarro();
        case 3 -> exibirVeiculos();
        default -> {
          System.out.println("Opção inválida!");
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