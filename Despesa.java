public class Despesa extends Transacao {
    public Despesa(String descricao, double valor, String data, Categoria categoria) {
        super(descricao, valor, data, categoria);
    }
    
    public Despesa(int id, String descricao, double valor, String data, Categoria categoria) {
        super(id, descricao, valor, data, categoria);
    }
    
    @Override
    public String getTipo() {
        return "DESPESA";
    }
}