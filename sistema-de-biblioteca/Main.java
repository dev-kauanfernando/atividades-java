import java.util.Scanner;

public class Main {
  Scanner sc = new Scanner(System.in);
  Biblioteca b = new Biblioteca();
  
  void limparConsole() {
    System.out.println("\033[2J\033[H");
    System.out.flush();
  }
  
  void pausarConsole() {
    System.out.println("\nPressione Enter para continuar...");
    sc.nextLine();
  }
  
  void tituloSecao(String titulo) {
    System.out.println("===== " + titulo + " =====\n");
  }
  
  int lerInteiro(String input) {
    while (true) {
      System.out.print(input);
      try {
        return Integer.parseInt(sc.nextLine());
      } catch (NumberFormatException e) {
        System.out.println("Digite somente números!!");
      }
    }
  }
  
  void adicionarLivro() {
    tituloSecao("CADASTRAR LIVROS");
    System.out.print("Título: ");
    String titulo = sc.nextLine();
    
    System.out.print("Autor: ");
    String autor = sc.nextLine();
    
    int anoPublicacao = lerInteiro("Data de Publicação: ");
    int numeroPaginas = lerInteiro("Número de Páginas: ");
    
    b.adicionarMaterial(new Livro(titulo, autor, anoPublicacao, numeroPaginas));
    
    System.out.println("\nLivro cadastrado com sucesso!");
  }
  
  void adicionarRevista() {
    tituloSecao("CADASTRAR REVISTAS");
    System.out.print("Título: ");
    String titulo = sc.nextLine();
    
    System.out.print("Autor: ");
    String autor = sc.nextLine();
    
    int anoPublicacao = lerInteiro("Data de Publicação: ");
    int edicao = lerInteiro("Edição: ");
    
    b.adicionarMaterial(new Revista(titulo, autor, anoPublicacao, edicao));
    
    System.out.println("\nRevista cadastrada com sucesso!");
  }
  
  void adicionarJornal() {
    tituloSecao("CADASTRAR JORNAIS");
    System.out.print("Título: ");
    String titulo = sc.nextLine();
    
    System.out.print("Autor: ");
    String autor = sc.nextLine();
    
    int anoPublicacao = lerInteiro("Data de Publicação: ");
    
    System.out.print("Data da Edição: ");
    String dataEdicao = sc.nextLine();
    
    b.adicionarMaterial(new Jornal(titulo, autor, anoPublicacao, dataEdicao));
    
    System.out.println("\nJornal cadastrado com sucesso!");
  }
  
  void listarMateriais() {
    tituloSecao("MATERIAIS");
    if (b.getMateriais().isEmpty()) {
      System.out.println("Sem materiais cadastrados.");
      return;
    }
    b.listarMateriais();
  }
  
  MaterialBiblioteca buscarComFeedback(String titulo) {
    MaterialBiblioteca material = b.buscarPorTitulo(titulo);
    
    if (material == null) {
      System.out.println("Material '" + titulo + "' não encontrado.");
      return null;
    }
    return material;
  }
  
  void buscarMaterial() {
    tituloSecao("BUSCAR MATERIAL");
    System.out.print("Título: ");
    String titulo = sc.nextLine();
    
    MaterialBiblioteca material = buscarComFeedback(titulo);
    if (material != null) material.exibirDetalhes();
  }
  
  void emprestarMaterial() {
    tituloSecao("EMPRESTAR MATERIAL");
    System.out.print("Título: ");
    String titulo = sc.nextLine();
    
    MaterialBiblioteca material = buscarComFeedback(titulo);
    if (material != null) {
      b.emprestarMaterial(material);
      System.out.println("Material removido da biblioteca.");
    }
  }
  
  int menu() {
    tituloSecao("MENU BIBLIOTECA");
    System.out.println("1 - Adicionar Livro");
    System.out.println("2 - Adicionar Revista");
    System.out.println("3 - Adicionar Jornal");
    System.out.println("4 - Listar Materiais");
    System.out.println("5 - Buscar por Título");
    System.out.println("6 - Emprestar Material");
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
          System.out.println("Saindo...");
          System.exit(0);
        }
        case 1 -> adicionarLivro();
        case 2 -> adicionarRevista();
        case 3 -> adicionarJornal();
        case 4 -> listarMateriais();
        case 5 -> buscarMaterial();
        case 6 -> emprestarMaterial();
        default -> {
          System.out.println("Opção inválida!\n");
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