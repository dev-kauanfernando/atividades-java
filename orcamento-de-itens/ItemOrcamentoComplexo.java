public class ItemOrcamentoComplexo extends ItemOrcamento {
  private ItemOrcamento[] subItens;
  
  public ItemOrcamentoComplexo(String historico, float valor, ItemOrcamento[] subItens) {
    super(historico, valor);
    this.subItens = subItens;
  }
  
  @Override
  public float getValor() {
    float soma = 0;
    for (ItemOrcamento item : subItens) {
      soma += item.getValor();
    }
    return soma;
  }
  
  public ItemOrcamento encontraItem(String historico) {
    for (ItemOrcamento item : subItens) {
      if (item.getHistorico().equalsIgnoreCase(historico)) {
        return item;
      }
    }
    return null;
  }
}