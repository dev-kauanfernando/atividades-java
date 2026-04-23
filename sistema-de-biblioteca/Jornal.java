public class Jornal extends MaterialBiblioteca {
  private String dataEdicao;
  
  public Jornal(String titulo, String autor, int anoPublicacao, String dataEdicao) {
    super(titulo, autor, anoPublicacao);
    this.dataEdicao = dataEdicao;
  }
  
  public String getDataEdicao() {
    return dataEdicao;
  }
  
  public void setDataEdicao(String dataEdicao) {
    this.dataEdicao = dataEdicao;
  }
  
  @Override
  public void exibirDetalhes() {
    System.out.println("-----Jornal-----" +
        "\nTítulo: " + getTitulo() +
        "\nAutor: " + getAutor() +
        "\nAno de Publicação: " + getAnoPublicacao() +
        "\nData da Edição: " + dataEdicao + "\n");
  }
}