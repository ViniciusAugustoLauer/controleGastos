import java.util.*;

public class GerenciadorDados {
    private List<Categoria> categorias;
    private List<Transacao> transacoes;
    
    public GerenciadorDados() {
        categorias = new ArrayList<>();
        transacoes = new ArrayList<>();
    }
    
    // Métodos para Categorias
    public void adicionarCategoria(Categoria categoria) {
        categorias.add(categoria);
    }
    
    public List<Categoria> getCategorias() {
        return categorias;
    }
    
    public Categoria buscarCategoriaPorId(int id) {
        for (Categoria c : categorias) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
    
    public void listarCategorias() {
        System.out.println("\n=== CATEGORIAS ===");
        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
        } else {
            for (Categoria c : categorias) {
                System.out.println(c);
            }
        }
    }
    
    public boolean excluirCategoria(int id) {
        for (int i = 0; i < categorias.size(); i++) {
            if (categorias.get(i).getId() == id) {
                categorias.remove(i);
                return true;
            }
        }
        return false;
    }
    
    // Métodos para Transações
    public void adicionarTransacao(Transacao transacao) {
        transacoes.add(transacao);
    }
    
    public List<Transacao> getTransacoes() {
        return transacoes;
    }
    
    public void listarTransacoes() {
        System.out.println("\n=== TODAS AS TRANSAÇÕES ===");
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transação cadastrada.");
        } else {
            for (Transacao t : transacoes) {
                System.out.println(t);
            }
        }
    }
    
    public void listarDespesas() {
        System.out.println("\n=== DESPESAS ===");
        boolean encontrou = false;
        for (Transacao t : transacoes) {
            if (t instanceof Despesa) {
                System.out.println(t);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhuma despesa cadastrada.");
        }
    }
    
    public void listarReceitas() {
        System.out.println("\n=== RECEITAS ===");
        boolean encontrou = false;
        for (Transacao t : transacoes) {
            if (t instanceof Receita) {
                System.out.println(t);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhuma receita cadastrada.");
        }
    }
    
    public boolean excluirTransacao(int id) {
        for (int i = 0; i < transacoes.size(); i++) {
            if (transacoes.get(i).getId() == id) {
                transacoes.remove(i);
                return true;
            }
        }
        return false;
    }
    
    public void buscarTransacoes(String termo) {
        System.out.println("\n=== RESULTADOS DA BUSCA ===");
        boolean encontrou = false;
        for (Transacao t : transacoes) {
            if (t.getDescricao().toLowerCase().contains(termo.toLowerCase())) {
                System.out.println(t);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhuma transação encontrada com o termo: " + termo);
        }
    }
    
    // Relatórios
    public void exibirSaldo() {
        double totalReceitas = 0;
        double totalDespesas = 0;
        
        for (Transacao t : transacoes) {
            if (t instanceof Receita) {
                totalReceitas += t.getValor();
            } else if (t instanceof Despesa) {
                totalDespesas += t.getValor();
            }
        }
        
        double saldo = totalReceitas - totalDespesas;
        
        System.out.println("\n=== SALDO ATUAL ===");
        System.out.printf("Total de Receitas: R$ %.2f\n", totalReceitas);
        System.out.printf("Total de Despesas: R$ %.2f\n", totalDespesas);
        System.out.printf("Saldo: R$ %.2f\n", saldo);
        
        if (saldo > 0) {
            System.out.println("Situação: Positivo (Você está economizando!)");
        } else if (saldo < 0) {
            System.out.println("Situação: Negativo (Cuidado com os gastos!)");
        } else {
            System.out.println("Situação: Equilibrado");
        }
    }
    
    public void exibirTotalPorCategoria() {
        System.out.println("\n=== TOTAL POR CATEGORIA ===");
        
        for (Categoria cat : categorias) {
            double totalDespesas = 0;
            double totalReceitas = 0;
            
            for (Transacao t : transacoes) {
                if (t.getCategoria().getId() == cat.getId()) {
                    if (t instanceof Despesa) {
                        totalDespesas += t.getValor();
                    } else if (t instanceof Receita) {
                        totalReceitas += t.getValor();
                    }
                }
            }
            
            if (totalDespesas > 0 || totalReceitas > 0) {
                System.out.println("\nCategoria: " + cat.getNome());
                System.out.printf("  Despesas: R$ %.2f\n", totalDespesas);
                System.out.printf("  Receitas: R$ %.2f\n", totalReceitas);
            }
        }
        
        if (transacoes.isEmpty()) {
            System.out.println("Nenhuma transação cadastrada.");
        }
    }
    
    // Persistência
    public void salvarDados() {
        salvarCategorias();
        salvarTransacoes();
    }
    
    public void carregarDados() {
        carregarCategorias();
        carregarTransacoes();
    }
    
    private void salvarCategorias() {
        List<String> linhas = new ArrayList<>();
        for (Categoria c : categorias) {
            linhas.add(c.toFileString());
        }
        GerenciadorArquivo.escreverArquivo("categorias.txt", linhas);
    }
    
    private void carregarCategorias() {
        List<String> linhas = GerenciadorArquivo.lerArquivo("categorias.txt");
        int maxId = 0;
        
        for (String linha : linhas) {
            String[] partes = linha.split(";");
            if (partes.length >= 3) {
                int id = Integer.parseInt(partes[0]);
                String nome = partes[1];
                String descricao = partes[2];
                
                categorias.add(new Categoria(id, nome, descricao));
                
                if (id > maxId) {
                    maxId = id;
                }
            }
        }
        
        if (maxId > 0) {
            Categoria.setContador(maxId + 1);
        }
    }
    
    private void salvarTransacoes() {
        List<String> linhas = new ArrayList<>();
        for (Transacao t : transacoes) {
            linhas.add(t.toFileString());
        }
        GerenciadorArquivo.escreverArquivo("transacoes.txt", linhas);
    }
    
    private void carregarTransacoes() {
        List<String> linhas = GerenciadorArquivo.lerArquivo("transacoes.txt");
        int maxId = 0;
        
        for (String linha : linhas) {
            String[] partes = linha.split(";");
            if (partes.length >= 6) {
                int id = Integer.parseInt(partes[0]);
                String descricao = partes[1];
                double valor = Double.parseDouble(partes[2]);
                String data = partes[3];
                int idCategoria = Integer.parseInt(partes[4]);
                String tipo = partes[5];
                
                Categoria categoria = buscarCategoriaPorId(idCategoria);
                if (categoria != null) {
                    if (tipo.equals("DESPESA")) {
                        transacoes.add(new Despesa(id, descricao, valor, data, categoria));
                    } else if (tipo.equals("RECEITA") && partes.length >= 7) {
                        String fonte = partes[6];
                        transacoes.add(new Receita(id, descricao, valor, data, categoria, fonte));
                    }
                    
                    if (id > maxId) {
                        maxId = id;
                    }
                }
            }
        }
        
        if (maxId > 0) {
            Transacao.setContador(maxId + 1);
        }
    }
    
    // Importação/Exportação
    public void exportarParaCSV() {
        // Exportar transações
        List<String[]> dadosTransacoes = new ArrayList<>();
        dadosTransacoes.add(new String[]{"ID", "Tipo", "Descrição", "Valor", "Data", "Categoria", "Fonte"});
        
        for (Transacao t : transacoes) {
            if (t instanceof Receita) {
                Receita r = (Receita) t;
                dadosTransacoes.add(new String[]{
                    String.valueOf(r.getId()),
                    "RECEITA",
                    r.getDescricao(),
                    String.valueOf(r.getValor()),
                    r.getData(),
                    r.getCategoria().getNome(),
                    r.getFonte()
                });
            } else {
                dadosTransacoes.add(new String[]{
                    String.valueOf(t.getId()),
                    "DESPESA",
                    t.getDescricao(),
                    String.valueOf(t.getValor()),
                    t.getData(),
                    t.getCategoria().getNome(),
                    ""
                });
            }
        }
        GerenciadorArquivo.exportarParaCSV("transacoes_exportadas.csv", dadosTransacoes);
        
        // Exportar categorias
        List<String[]> dadosCategorias = new ArrayList<>();
        dadosCategorias.add(new String[]{"ID", "Nome", "Descrição"});
        
        for (Categoria c : categorias) {
            dadosCategorias.add(new String[]{
                String.valueOf(c.getId()),
                c.getNome(),
                c.getDescricao()
            });
        }
        GerenciadorArquivo.exportarParaCSV("categorias_exportadas.csv", dadosCategorias);
    }
    /**
 * Importa dados de arquivos CSV
 */
public void importarDeCSV() {
    System.out.println("\n📥 IMPORTANDO DADOS DE CSV");
    System.out.println("=========================");
    
    // Verificar se os arquivos existem
    boolean temCategorias = GerenciadorArquivo.arquivoExiste("categorias_exportadas.csv");
    boolean temTransacoes = GerenciadorArquivo.arquivoExiste("transacoes_exportadas.csv");
    
    if (!temCategorias && !temTransacoes) {
        System.out.println("❌ Nenhum arquivo CSV encontrado na pasta!");
        System.out.println("Certifique-se de que existem os arquivos:");
        System.out.println("- categorias_exportadas.csv");
        System.out.println("- transacoes_exportadas.csv");
        return;
    }
    
    int categoriasImportadas = 0;
    int transacoesImportadas = 0;
    
    // Importar categorias primeiro (se existir o arquivo)
    if (temCategorias) {
        System.out.println("\n📂 Importando categorias...");
        List<String[]> dadosCategorias = GerenciadorArquivo.importarCSV("categorias_exportadas.csv");
        
        if (!dadosCategorias.isEmpty()) {
            // Pular cabeçalho (primeira linha)
            for (int i = 1; i < dadosCategorias.size(); i++) {
                String[] linha = dadosCategorias.get(i);
                
                if (linha.length >= 3) {
                    try {
                        // Converter string para inteiro
                        String idStr = linha[0].trim();
                        int id = Integer.parseInt(idStr);
                        String nome = linha[1].trim();
                        String descricao = linha[2].trim();
                        
                        // Verificar se categoria já existe
                        boolean existe = false;
                        for (Categoria cat : categorias) {
                            if (cat.getId() == id) {
                                existe = true;
                                break;
                            }
                        }
                        
                        if (!existe) {
                            categorias.add(new Categoria(id, nome, descricao));
                            categoriasImportadas++;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️  Erro ao converter ID: " + linha[0]);
                    }
                }
            }
            System.out.println("✅ Categorias importadas: " + categoriasImportadas);
        }
    }
    
    // Importar transações
    if (temTransacoes) {
        System.out.println("\n💰 Importando transações...");
        List<String[]> dadosTransacoes = GerenciadorArquivo.importarCSV("transacoes_exportadas.csv");
        
        if (!dadosTransacoes.isEmpty()) {
            // Pular cabeçalho
            for (int i = 1; i < dadosTransacoes.size(); i++) {
                String[] linha = dadosTransacoes.get(i);
                
                if (linha.length >= 6) {
                    try {
                        // Extrair dados da linha
                        int id = Integer.parseInt(linha[0].trim());
                        String tipo = linha[1].trim();
                        String descricao = linha[2].trim();
                        double valor = Double.parseDouble(linha[3].trim());
                        String data = linha[4].trim();
                        String nomeCategoria = linha[5].trim();
                        String fonte = linha.length > 6 ? linha[6].trim() : "";
                        
                        // Buscar categoria pelo nome
                        Categoria categoria = null;
                        for (Categoria cat : categorias) {
                            if (cat.getNome().equalsIgnoreCase(nomeCategoria)) {
                                categoria = cat;
                                break;
                            }
                        }
                        
                        // Se categoria não existe, criar uma nova
                        if (categoria == null) {
                            System.out.println("⚠️  Categoria '" + nomeCategoria + "' não encontrada. Criando nova...");
                            categoria = new Categoria(nomeCategoria, "Importada do CSV");
                            categorias.add(categoria);
                        }
                        
                        // Verificar se transação já existe
                        boolean existe = false;
                        for (Transacao trans : transacoes) {
                            if (trans.getId() == id) {
                                existe = true;
                                break;
                            }
                        }
                        
                        if (!existe) {
                            if (tipo.equalsIgnoreCase("DESPESA")) {
                                transacoes.add(new Despesa(id, descricao, valor, data, categoria));
                            } else if (tipo.equalsIgnoreCase("RECEITA")) {
                                transacoes.add(new Receita(id, descricao, valor, data, categoria, fonte));
                            }
                            transacoesImportadas++;
                        }
                        
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️  Erro ao converter linha: " + String.join(";", linha));
                    }
                } else {
                    System.out.println("⚠️  Linha incompleta: " + String.join(";", linha));
                }
            }
            System.out.println("✅ Transações importadas: " + transacoesImportadas);
        }
    }
    
    System.out.println("\n📊 RESUMO DA IMPORTAÇÃO:");
    System.out.println("Categorias: " + categoriasImportadas);
    System.out.println("Transações: " + transacoesImportadas);
    System.out.println("✅ Importação concluída!");
}
}