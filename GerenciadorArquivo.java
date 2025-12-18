import java.io.*;
import java.util.*;

public class GerenciadorArquivo {
    
    // Método para ler um arquivo e retornar as linhas em uma lista
    public static List<String> lerArquivo(String nomeArquivo) {
        List<String> linhas = new ArrayList<>();
        try {
            File arquivo = new File(nomeArquivo);
            if (!arquivo.exists()) {
                System.out.println("Arquivo " + nomeArquivo + " não existe. Será criado automaticamente.");
                return linhas;
            }
            
            BufferedReader reader = new BufferedReader(new FileReader(arquivo));
            String linha;
            while ((linha = reader.readLine()) != null) {
                linhas.add(linha);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo " + nomeArquivo + ": " + e.getMessage());
        }
        return linhas;
    }
    
    // Método para escrever uma lista de strings em um arquivo
    public static void escreverArquivo(String nomeArquivo, List<String> linhas) {
        try {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
                for (String linha : linhas) {
                    writer.write(linha);
                    writer.newLine();
                }
            }
            System.out.println("Arquivo " + nomeArquivo + " salvo com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao escrever arquivo " + nomeArquivo + ": " + e.getMessage());
        }
    }
    
    // Método para exportar dados para um arquivo CSV
    public static void exportarParaCSV(String nomeArquivo, List<String[]> dados) {
        try {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
                for (String[] linha : dados) {
                    // Usa vírgula como separador
                    writer.write(String.join(",", linha));
                    writer.newLine();
                }
            }
            System.out.println("Dados exportados para " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao exportar CSV: " + e.getMessage());
        }
    }

public static List<String[]> importarCSV(String nomeArquivo) {
    List<String[]> dados = new ArrayList<>();
    
    try {
        File arquivo = new File(nomeArquivo);
        
        // Verifica se o arquivo existe
        if (!arquivo.exists()) {
            System.out.println("✗ Arquivo " + nomeArquivo + " não encontrado!");
            return dados;
        }
        
        BufferedReader leitor = new BufferedReader(new FileReader(arquivo));
        String linha;
        int linhaNumero = 0;
        
        // Lê cada linha do arquivo CSV
        while ((linha = leitor.readLine()) != null) {
            linhaNumero++;
            
            // Remove espaços em branco no início e fim
            linha = linha.trim();
            
            // Ignora linhas vazias
            if (linha.isEmpty()) {
                continue;
            }
            
            // Detecta o separador (vírgula ou ponto-e-vírgula)
            String separador = detectarSeparador(linha);
            
            // Divide a linha usando o separador detectado
            String[] campos = linha.split(separador);
            
            // Remove aspas dos campos, se existirem
            for (int i = 0; i < campos.length; i++) {
                campos[i] = campos[i].trim().replaceAll("^\"|\"$", "");
            }
            
            dados.add(campos);
            System.out.println("   Linha " + linhaNumero + ": " + campos.length + " campos");
        }
        
        leitor.close();
        System.out.println("✓ Arquivo " + nomeArquivo + " lido com sucesso!");
        System.out.println("  Total de linhas: " + (linhaNumero - 1) + " (excluindo cabeçalho)");
        
    } catch (IOException erro) {
        System.out.println("✗ Erro ao importar CSV: " + erro.getMessage());
    }
    
    return dados;
}

private static String detectarSeparador(String linha) {
    // Conta vírgulas e ponto-e-vírgulas
    int contadorVirgulas = 0;
    int contadorPontoVirgulas = 0;
    
    for (int i = 0; i < linha.length(); i++) {
        char c = linha.charAt(i);
        if (c == ',') contadorVirgulas++;
        if (c == ';') contadorPontoVirgulas++;
    }
    
    // Usa o que tiver mais ocorrências
    if (contadorVirgulas > contadorPontoVirgulas) {
        return ",";
    } else {
        return ";";
    }
}
    
    // Método para salvar objetos serializados (opcional)
    public static void salvarObjetosSerializados(String nomeArquivo, Object objeto) {
        try {
            try (FileOutputStream fileOut = new FileOutputStream(nomeArquivo)) {
                ObjectOutputStream out = new ObjectOutputStream(fileOut);
                out.writeObject(objeto);
                out.close();
            }
            System.out.println("Objetos serializados salvos em " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao salvar objetos serializados: " + e.getMessage());
        }
    }
    
    // Método para carregar objetos serializados (opcional)
    public static Object carregarObjetosSerializados(String nomeArquivo) {
        try {
            FileInputStream fileIn = new FileInputStream(nomeArquivo);
            ObjectInputStream in = new ObjectInputStream(fileIn);
            Object objeto = in.readObject();
            in.close();
            fileIn.close();
            System.out.println("Objetos serializados carregados de " + nomeArquivo);
            return objeto;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar objetos serializados: " + e.getMessage());
            return null;
        }
    }
    
    // Método para verificar se um arquivo existe
    public static boolean arquivoExiste(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);
        return arquivo.exists();
    }
    
    // Método para criar um arquivo vazio se não existir
    public static void criarArquivoSeNaoExistir(String nomeArquivo) {
        try {
            File arquivo = new File(nomeArquivo);
            if (!arquivo.exists()) {
                arquivo.createNewFile();
                System.out.println("Arquivo " + nomeArquivo + " criado com sucesso!");
            }
        } catch (IOException e) {
            System.out.println("Erro ao criar arquivo " + nomeArquivo + ": " + e.getMessage());
        }
    }
    
    // Método para apagar um arquivo
    public static void apagarArquivo(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);
        if (arquivo.delete()) {
            System.out.println("Arquivo " + nomeArquivo + " apagado com sucesso!");
        } else {
            System.out.println("Falha ao apagar arquivo " + nomeArquivo);
        }
    }
    
  
}