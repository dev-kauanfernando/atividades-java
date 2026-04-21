public class Jornal extends  MaterialBiblioteca {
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
  protected void exibirDetalhes() {
    System.out.println("Jornal: " + getTitulo() +
        "\nAutor: " + getAutor() +
        "\nAno: " + getAnoPublicacao() +
        "\nData da edição: " + dataEdicao + "\n");
  }
}