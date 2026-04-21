public class Livro extends  MaterialBiblioteca {
  private int numeroPaginas;

  public Livro(String titulo, String autor, int anoPublicacao, int numeroPaginas) {
    super(titulo, autor, anoPublicacao);
    this.numeroPaginas = numeroPaginas;
  }

  public int getNumeroPaginas() {
    return numeroPaginas;
  }

  public void setNumeroPaginas(int numeroPaginas) {
    this.numeroPaginas = numeroPaginas;
  }

  @Override
  protected void exibirDetalhes() {
    System.out.println("Livro: " + getTitulo() +
        "\nAutor: " + getAutor() +
        "\nAno: " + getAnoPublicacao() +
        "\nPaginas: " + numeroPaginas + "\n");
  }
}