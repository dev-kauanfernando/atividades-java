public abstract class MaterialBiblioteca {
  protected String titulo;
  protected String autor;
  protected int anoPublicacao;

  public MaterialBiblioteca(String titulo, String autor, int anoPublicacao) {
    this.titulo = titulo;
    this.autor = autor;
    this.anoPublicacao = anoPublicacao;
  }

  protected String getTitulo() {
    return titulo;
  }

  protected void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  protected String getAutor() {
    return autor;
  }

  protected void setAutor(String autor) {
    this.autor = autor;
  }

  protected int getAnoPublicacao() {
    return anoPublicacao;
  }

  protected void setAnoPublicacao(int anoPublicacao) {
    this.anoPublicacao = anoPublicacao;
  }

  protected abstract void exibirDetalhes();

  protected void emprestar() {
    Cores.sucesso("Material '" + titulo + "' emprestado.\n");
  }
}