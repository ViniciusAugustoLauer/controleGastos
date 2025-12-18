import java.util.Scanner;

public class SistemaControleGastos {
    private static final Scanner scanner = new Scanner(System.in);
    private static final GerenciadorDados gerenciador = new GerenciadorDados();
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CONTROLE DE GASTOS PESSOAIS ===");
        System.out.println("=============================================\n");
        
        // Carregar dados dos arquivos
        gerenciador.carregarDados();
        
        // Menu principal
        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Gerenciar Transações");
            System.out.println("2. Gerenciar Categorias");
            System.out.println("3. Relatórios");
            System.out.println("4. Importar/Exportar Dados");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    menuTransacoes();
                    break;
                case 2:
                    menuCategorias();
                    break;
                case 3:
                    menuRelatorios();
                    break;
                case 4:
                    menuImportarExportar();
                    break;
                case 0:
                    gerenciador.salvarDados();
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 0);
        
        scanner.close();
    }
    
    // MENU DE TRANSAÇÕES
    private static void menuTransacoes() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR TRANSAÇÕES ===");
            System.out.println("1. Adicionar Despesa");
            System.out.println("2. Adicionar Receita");
            System.out.println("3. Listar Todas as Transações");
            System.out.println("4. Listar Despesas");
            System.out.println("5. Listar Receitas");
            System.out.println("6. Excluir Transação");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            
            opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    adicionarDespesa();
                    break;
                case 2:
                    adicionarReceita();
                    break;
                case 3:
                    gerenciador.listarTransacoes();
                    break;
                case 4:
                    gerenciador.listarDespesas();
                    break;
                case 5:
                    gerenciador.listarReceitas();
                    break;
                case 6:
                    excluirTransacao();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    // MENU DE CATEGORIAS
    private static void menuCategorias() {
        int opcao;
        do {
            System.out.println("\n=== GERENCIAR CATEGORIAS ===");
            System.out.println("1. Adicionar Categoria");
            System.out.println("2. Listar Categorias");
            System.out.println("3. Excluir Categoria");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            
            opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    adicionarCategoria();
                    break;
                case 2:
                    gerenciador.listarCategorias();
                    break;
                case 3:
                    excluirCategoria();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    // MENU DE RELATÓRIOS
    private static void menuRelatorios() {
        int opcao;
        do {
            System.out.println("\n=== RELATÓRIOS ===");
            System.out.println("1. Saldo Atual");
            System.out.println("2. Total por Categoria");
            System.out.println("3. Buscar Transações por Descrição");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            
            opcao = lerInteiro();
            
            switch (opcao) {
                case 1:
                    gerenciador.exibirSaldo();
                    break;
                case 2:
                    gerenciador.exibirTotalPorCategoria();
                    break;
                case 3:
                    buscarTransacoes();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
    
    // MENU IMPORTAR/EXPORTAR
    private static void menuImportarExportar() {
    int opcao;
    do {
        System.out.println("\n🔄 IMPORTAR/EXPORTAR DADOS");
        System.out.println("=========================");
        System.out.println("1. 📤 Exportar Dados para CSV");
        System.out.println("2. 📥 Importar Dados de CSV");
        System.out.println("0. ↩️  Voltar");
        System.out.print("Escolha: ");
        
        opcao = lerInteiro();
        
        switch (opcao) {
            case 1:
                gerenciador.exportarParaCSV();
                break;
            case 2:
                System.out.println("\n⚠️  ATENÇÃO:");
                System.out.println("Esta operação irá adicionar dados do CSV ao sistema.");
                System.out.println("Os dados existentes NÃO serão removidos.");
                System.out.print("Continuar? (S/N): ");
                String resposta = scanner.nextLine();
                if (resposta.equalsIgnoreCase("S")) {
                    gerenciador.importarDeCSV();
                } else {
                    System.out.println("Importação cancelada.");
                }
                break;
            case 0:
                break;
            default:
                System.out.println("❌ Opção inválida!");
        }
    } while (opcao != 0);
}
    
    // MÉTODOS PARA ADICIONAR DADOS
    
    private static void adicionarDespesa() {
        System.out.println("\n--- NOVA DESPESA ---");
        
        if (gerenciador.getCategorias().isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada. Cadastre uma categoria primeiro.");
            return;
        }
        
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Valor: R$ ");
        double valor = lerDouble();
        
        System.out.print("Data (dd/mm/aaaa): ");
        String data = scanner.nextLine();
        
        System.out.println("\nCategorias disponíveis:");
        gerenciador.listarCategorias();
        
        System.out.print("ID da categoria: ");
        int idCategoria = lerInteiro();
        
        Categoria categoria = gerenciador.buscarCategoriaPorId(idCategoria);
        if (categoria == null) {
            System.out.println("Categoria não encontrada!");
            return;
        }
        
        Despesa despesa = new Despesa(descricao, valor, data, categoria);
        gerenciador.adicionarTransacao(despesa);
        System.out.println("Despesa adicionada com sucesso! ID: " + despesa.getId());
    }
    
    private static void adicionarReceita() {
        System.out.println("\n--- NOVA RECEITA ---");
        
        if (gerenciador.getCategorias().isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada. Cadastre uma categoria primeiro.");
            return;
        }
        
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Valor: R$ ");
        double valor = lerDouble();
        
        System.out.print("Data (dd/mm/aaaa): ");
        String data = scanner.nextLine();
        
        System.out.print("Fonte da receita: ");
        String fonte = scanner.nextLine();
        
        System.out.println("\nCategorias disponíveis:");
        gerenciador.listarCategorias();
        
        System.out.print("ID da categoria: ");
        int idCategoria = lerInteiro();
        
        Categoria categoria = gerenciador.buscarCategoriaPorId(idCategoria);
        if (categoria == null) {
            System.out.println("Categoria não encontrada!");
            return;
        }
        
        Receita receita = new Receita(descricao, valor, data, categoria, fonte);
        gerenciador.adicionarTransacao(receita);
        System.out.println("Receita adicionada com sucesso! ID: " + receita.getId());
    }
    
    private static void adicionarCategoria() {
        System.out.println("\n--- NOVA CATEGORIA ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        
        Categoria categoria = new Categoria(nome, descricao);
        gerenciador.adicionarCategoria(categoria);
        System.out.println("Categoria adicionada com sucesso! ID: " + categoria.getId());
    }
    
    // MÉTODOS PARA EXCLUIR DADOS
    
    private static void excluirTransacao() {
        gerenciador.listarTransacoes();
        if (gerenciador.getTransacoes().isEmpty()) return;
        
        System.out.print("\nID da transação a excluir: ");
        int id = lerInteiro();
        
        if (gerenciador.excluirTransacao(id)) {
            System.out.println("Transação excluída com sucesso!");
        } else {
            System.out.println("Transação não encontrada.");
        }
    }
    
    private static void excluirCategoria() {
        gerenciador.listarCategorias();
        if (gerenciador.getCategorias().isEmpty()) return;
        
        System.out.print("\nID da categoria a excluir: ");
        int id = lerInteiro();
        
        if (gerenciador.excluirCategoria(id)) {
            System.out.println("Categoria excluída com sucesso!");
        } else {
            System.out.println("Categoria não encontrada.");
        }
    }
    
    // MÉTODO PARA BUSCAR TRANSAÇÕES
    
    private static void buscarTransacoes() {
        System.out.print("\nDigite o termo para buscar: ");
        String termo = scanner.nextLine();
        gerenciador.buscarTransacoes(termo);
    }
    
    // MÉTODOS AUXILIARES
    
    private static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor, digite um número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // Limpar o buffer
        return valor;
    }
    
    private static double lerDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Por favor, digite um valor válido: ");
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine(); // Limpar o buffer
        return valor;
    }
}