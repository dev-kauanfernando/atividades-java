public class Senha {
    private int numero;
    private String tipo;
    
    public Senha(int numero, String tipo) {
        this.numero = numero;
        this.tipo = tipo;
    }
    
    @Override
    public String toString() {
        return tipo + numero;
    }
}