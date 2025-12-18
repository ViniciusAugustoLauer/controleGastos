public class Receita extends Transacao {
    private String fonte;
    
    public Receita(String descricao, double valor, String data, Categoria categoria, String fonte) {
        super(descricao, valor, data, categoria);
        this.fonte = fonte;
    }
    
    public Receita(int id, String descricao, double valor, String data, Categoria categoria, String fonte) {
        super(id, descricao, valor, data, categoria);
        this.fonte = fonte;
    }
    
    public String getFonte() { return fonte; }
    public void setFonte(String fonte) { this.fonte = fonte; }
    
    @Override
    public String getTipo() {
        return "RECEITA";
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Fonte: " + fonte;
    }
    
    @Override
    public String toFileString() {
        return super.toFileString() + ";" + fonte;
    }
}