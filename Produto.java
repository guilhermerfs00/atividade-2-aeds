import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Classe que representa um produto no sistema.
 */
public class Produto {
    
    private String tipo;
    private String descricao;
    private double custo;
    private double margem;
    private LocalDate validadeMaxima;
    
    /**
     * Construtor para produto sem data de validade.
     * @param tipo Tipo do produto
     * @param descricao Descrição do produto
     * @param custo Custo do produto
     * @param margem Margem de lucro do produto
     */
    public Produto(String tipo, String descricao, double custo, double margem) {
        this.tipo = tipo;
        this.descricao = descricao;
        this.custo = custo;
        this.margem = margem;
        this.validadeMaxima = null;
    }
    
    /**
     * Construtor para produto com data de validade.
     * @param tipo Tipo do produto
     * @param descricao Descrição do produto
     * @param custo Custo do produto
     * @param margem Margem de lucro do produto
     * @param validade Data de validade do produto
     */
    public Produto(String tipo, String descricao, double custo, double margem, LocalDate validade) {
        this.tipo = tipo;
        this.descricao = descricao;
        this.custo = custo;
        this.margem = margem;
        this.validadeMaxima = validade;
    }
    
    /**
     * Calcula o preço final do produto (custo + margem).
     * @return Preço final do produto
     */
    public double getPrecoFinal() {
        return custo + margem;
    }
    
    /**
     * Alias para getPrecoFinal() - mantém compatibilidade com código existente.
     * @return Preço de venda do produto
     */
    public double valorDeVenda() {
        return getPrecoFinal();
    }
    
    /**
     * Cria um produto a partir de uma linha de texto do arquivo.
     * Formato esperado: "tipo;descrição;custo;margem[;validade]"
     * @param linha Linha de texto com dados do produto
     * @return Produto criado a partir dos dados
     */
    public static Produto criarDoTexto(String linha) {
        String[] partes = linha.split(";");
        
        if (partes.length < 4) {
            throw new IllegalArgumentException("Formato de linha inválido: " + linha);
        }
        
        String tipo = partes[0].trim();
        String descricao = partes[1].trim();
        double custo = Double.parseDouble(partes[2].trim());
        double margem = Double.parseDouble(partes[3].trim());
        
        if (partes.length >= 5 && !partes[4].trim().isEmpty()) {
            // Produto com data de validade
            LocalDate validade = LocalDate.parse(partes[4].trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            return new Produto(tipo, descricao, custo, margem, validade);
        } else {
            // Produto sem data de validade
            return new Produto(tipo, descricao, custo, margem);
        }
    }
    
    // Getters
    public String getTipo() {
        return tipo;
    }
    
    public String getDescricao() {
        return descricao;
    }
    
    public double getCusto() {
        return custo;
    }
    
    public double getMargem() {
        return margem;
    }
    
    public LocalDate getValidadeMaxima() {
        return validadeMaxima;
    }
    
    @Override
    public String toString() {
        if (validadeMaxima != null) {
            return String.format("%s - %s (R$ %.2f) - Validade: %s", 
                tipo, descricao, getPrecoFinal(), validadeMaxima.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        } else {
            return String.format("%s - %s (R$ %.2f)", tipo, descricao, getPrecoFinal());
        }
    }
}