public class Revista extends MaterialBiblioteca {
  private int edicao;
  
  public Revista(String titulo, String autor, int anoPublicacao, int edicao) {
    super(titulo, autor, anoPublicacao);
    this.edicao = edicao;
  }
  
  public int getEdicao() {
    return edicao;
  }
  
  public void setEdicao(int edicao) {
    this.edicao = edicao;
  }
  
  @Override
  public void exibirDetalhes() {
    System.out.println("-----Revista-----" +
        "\nTítulo: " + getTitulo() +
        "\nAutor: " + getAutor() +
        "\nAno de Publicação: " + getAnoPublicacao() +
        "\nEdição: " + edicao + "\n");
  }
}