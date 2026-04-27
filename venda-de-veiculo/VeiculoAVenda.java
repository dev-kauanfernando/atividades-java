public abstract class VeiculoAVenda {
  protected String tipo;
  protected int ano;
  protected double precoDeVenda;
  
  protected VeiculoAVenda(String tipo, int ano, double precoDeVenda) {
    this.tipo = tipo;
    this.ano = ano;
    this.precoDeVenda = precoDeVenda;
  }
  
  protected String getTipo() {
    return tipo;
  }
  
  protected void setTipo(String tipo) {
    this.tipo = tipo;
  }
  
  protected int getAno() {
    return ano;
  }
  
  protected void setAno(int ano) {
    this.ano = ano;
  }
  
  protected double getPrecoDeVenda() {
    return precoDeVenda;
  }
  
  protected void setPrecoDeVenda(double precoDeVenda) {
    this.precoDeVenda = precoDeVenda;
  }
  
  protected void exibirDetalhes() {
    System.out.println("Tipo: " + tipo +
        "\nAno: " + ano +
        String.format("\nPreço: %.2f R$", precoDeVenda));
  }
}