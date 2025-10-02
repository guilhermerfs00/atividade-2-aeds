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