import java.io.Serializable;

public class Categoria implements Serializable {
    private int id;
    private String nome;
    private String descricao;
    private static int contador = 1;
    
    public Categoria(String nome, String descricao) {
        this.id = contador++;
        this.nome = nome;
        this.descricao = descricao;
    }
    
    public Categoria(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        if (id >= contador) {
            contador = id + 1;
        }
    }
    
    public int getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Descrição: " + descricao;
    }
    
    public String toFileString() {
        return id + ";" + nome + ";" + descricao;
    }
    
    public static void setContador(int valor) {
        contador = valor;
    }
}