import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
  List<MaterialBiblioteca> materiais = new ArrayList<>();
  
  public void adicionarMaterial(MaterialBiblioteca material) {
    materiais.add(material);
  }
  
  public List<MaterialBiblioteca> getMateriais() {
    return materiais;
  }
  
  public void listarMateriais() {
    for (MaterialBiblioteca m : materiais) {
      m.exibirDetalhes();
    }
  }
  
  public MaterialBiblioteca buscarPorTitulo(String titulo) {
    if (materiais.isEmpty()) return null;
    
    for (MaterialBiblioteca m : materiais) {
      if (m.getTitulo().equalsIgnoreCase(titulo)) {
        return m;
      }
    }
    return null;
  }
  
  public void emprestarMaterial(MaterialBiblioteca material) {
    if (materiais.isEmpty()) return;
    
    material.emprestar();
    materiais.remove(material);
  }
}