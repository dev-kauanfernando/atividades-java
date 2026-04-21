import java.util.Scanner;

public class Main {
  Scanner sc = new Scanner(System.in);
  Biblioteca b = new Biblioteca();
  
  void limparConsole() {
    System.out.print("\033[2J\033[H");
    System.out.flush();
  }
  
  void pausarConsole() {
    Cores.input("Pressione Enter para continuar...");
    sc.nextLine();
  }
  
  int lerInteiro(String mensagem) {
    while (true) {
      Cores.input(mensagem);
      try {
        return Integer.parseInt(sc.nextLine());
      } catch (NumberFormatException e) {
        Cores.error("Digite somente números!!");
      }
    }
  }
  
  void adicionarLivro() {
    Cores.titulo("Adicionar Livros");
    Cores.input("Título: ");
    String tituloLivro = sc.nextLine();
    
    Cores.input("Autor: ");
    String autorLivro = sc.nextLine();
    
    int anoPublicacaoLivro = lerInteiro("Ano de Publicação: ");
    
    int numeroPaginas = lerInteiro("Numero de Páginas: ");
    
    b.adicionarMaterial(new Livro(tituloLivro, autorLivro, anoPublicacaoLivro, numeroPaginas));
    
    Cores.sucesso("\nMaterial adicionado com sucesso!\n");
  }
  
  void adicionarRevista() {
    Cores.titulo("Adicionar Revistas");
    Cores.input("Título: ");
    String tituloRevista = sc.nextLine();
    
    Cores.input("Autor: ");
    String autorRevista = sc.nextLine();
    
    int anoPublicacaoRevista = lerInteiro("Ano de Publicação: ");
    
    int edicao = lerInteiro("Edição: ");
    
    b.adicionarMaterial(new Revista(tituloRevista, autorRevista, anoPublicacaoRevista, edicao));
    
    Cores.sucesso("\nMaterial adicionado com sucesso!\n");
  }
  
  void adicionarJornal() {
    Cores.titulo("Adicionar Jornais");
    Cores.input("Título: ");
    String tituloJornal = sc.nextLine();
    
    Cores.input("Autor: ");
    String autorJornal = sc.nextLine();
    
    int anoPublicacaoJornal = lerInteiro("Ano de Publicação: ");
    
    Cores.input("Data da edição: ");
    String dataEdicao = sc.nextLine();
    
    b.adicionarMaterial(new Jornal(tituloJornal, autorJornal, anoPublicacaoJornal, dataEdicao));
    
    Cores.sucesso("\nMaterial adicionado com sucesso!\n");
  }
  
  void listarMateriais() {
    Cores.titulo("Listar Materiais");
    b.listarMateriais();
  }
  
  MaterialBiblioteca buscar() {
    Cores.input("Digite o título: ");
    String titulo = sc.nextLine();
    
    return b.buscarPorTitulo(titulo);
  }
  
  void buscarMaterial() {
    Cores.titulo("Buscar Material");
    buscar();
  }
  
  void emprestarMaterial() {
    Cores.titulo("Emprestar Materiais");
    MaterialBiblioteca m = buscar();
    
    if (m == null) {
      Cores.error("Sem materiais para emprestar.\n");
      return;
    }
    b.emprestarMaterial(m);
  }
  
  int menu() {
    Cores.titulo("MENU BIBLIOTECA");
    Cores.opcao("1 - Adicionar Livro");
    Cores.opcao("2 - Adicionar Revista");
    Cores.opcao("3 - Adicionar Jornal");
    Cores.opcao("4 - Listar Materiais");
    Cores.opcao("5 - Buscar por Título");
    Cores.opcao("6 - Emprestar Material");
    Cores.opcao("0 - Sair\n");
    return lerInteiro("Escolha uma opção: ");
  }
  
  void rodarMenu() {
    int op;
    do {
      op = menu();
      limparConsole();
      
      switch(op) {
        case 0 -> {
          Cores.sucesso("Saindo...\n");
          System.exit(0);
        }
        case 1 -> adicionarLivro();
        case 2 -> adicionarRevista();
        case 3 -> adicionarJornal();
        case 4 -> listarMateriais();
        case 5 -> buscarMaterial();
        case 6 -> emprestarMaterial();
        default -> Cores.error("Opção inválida!\n");
      }
      pausarConsole();
      limparConsole();
    } while (op != 0);
    sc.close();
  }
  
  public static void main(String[] args) {
    new Main().rodarMenu();
  }
}