import java.util.ArrayList;

public class Biblioteca {
  ArrayList<MaterialBiblioteca> listaMateriais = new ArrayList<>();

  private boolean temMaterial() {
    if (listaMateriais.isEmpty()) {
      Cores.error("Material não encontrado.\n");
      return false;
    }
    return true;
  }

  public void adicionarMaterial(MaterialBiblioteca material) {
    listaMateriais.add(material);
  }

  public void listarMateriais() {
    if (!temMaterial()) return;

    for (MaterialBiblioteca mb : listaMateriais) {
      mb.exibirDetalhes();
    }
  }

  public MaterialBiblioteca buscarPorTitulo(String titulo) {
    if (!temMaterial()) return null;

    for (MaterialBiblioteca mb : listaMateriais) {
      if (mb.getTitulo().equalsIgnoreCase(titulo)) {
        mb.exibirDetalhes();
        return mb;
      }
    }
    Cores.error("Material '" + titulo + "' não encontrado.\n");
    return null;
  }

  public void emprestarMaterial(MaterialBiblioteca material) {
    material.emprestar();
    listaMateriais.remove(material);
  }
}