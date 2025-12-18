import java.io.Serializable;

public abstract class Transacao implements Serializable {
    private int id;
    private String descricao;
    private double valor;
    private String data;
    private Categoria categoria;
    private static int contador = 1;
    
    public Transacao(String descricao, double valor, String data, Categoria categoria) {
        this.id = contador++;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }
    
    public Transacao(int id, String descricao, double valor, String data, Categoria categoria) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
        if (id >= contador) {
            contador = id + 1;
        }
    }
    
    public int getId() { return id; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    
    public abstract String getTipo();
    
    @Override
    public String toString() {
        return "ID: " + id + " | Tipo: " + getTipo() + " | Descrição: " + descricao + 
               " | Valor: R$ " + String.format("%.2f", valor) + " | Data: " + data + 
               " | Categoria: " + categoria.getNome();
    }
    
    public String toFileString() {
        return id + ";" + descricao + ";" + valor + ";" + data + ";" + categoria.getId() + ";" + getTipo();
    }
    
    public static void setContador(int valor) {
        contador = valor;
    }
}