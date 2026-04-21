public class Cores {
  private static final String RESET  = "\033[0m";
  private static final String AMARELO = "\033[33m";
  private static final String VERDE  = "\033[32m";
  private static final String VERMELHO = "\033[31m";
  
  public static void titulo(String titulo) {
    System.out.println(AMARELO + "===== " + titulo + " =====\n" + RESET);
  }
  
  public static void opcao(String opcao) {
    System.out.println(AMARELO + opcao + RESET);
  }
  
  public static void input(String input) {
    System.out.print(AMARELO + input + RESET);
  }
  
  public static void error(String error) {
    System.out.println(VERMELHO + error + RESET);
  }
  
  public static void sucesso(String sucesso) {
    System.out.println(VERDE + sucesso + RESET);
  }
}