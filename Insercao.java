import java.util.Comparator;

/**
 * Implementação do algoritmo de ordenação Insertion Sort (Inserção).
 */
public class Insercao<T extends Comparable<T>> implements IOrdenator<T> {
    
    private Comparator<T> comparador;
    private long comparacoes;
    private long movimentacoes;
    private long inicio;
    private long termino;
    
    public Insercao() {
        this.comparacoes = 0;
        this.movimentacoes = 0;
        setComparador(T::compareTo);
    }
    
    public Insercao(Comparator<T> comparador) {
        this.comparacoes = 0;
        this.movimentacoes = 0;
        setComparador(comparador);
    }
    
    @Override
    public void setComparador(Comparator<T> comparador) {
        this.comparador = comparador;
    }
    
    @Override
    public T[] ordenar(T[] dados) {
        @SuppressWarnings("unchecked")
        T[] dadosOrdenados = (T[]) new Comparable[dados.length];
        System.arraycopy(dados, 0, dadosOrdenados, 0, dados.length);
        
        comparacoes = 0;
        movimentacoes = 0;
        iniciar();
        
        for (int i = 1; i < dadosOrdenados.length; i++) {
            T chave = dadosOrdenados[i];
            int j = i - 1;
            
            // Move elementos que são maiores que a chave uma posição à frente
            while (j >= 0) {
                comparacoes++;
                if (comparador.compare(dadosOrdenados[j], chave) > 0) {
                    dadosOrdenados[j + 1] = dadosOrdenados[j];
                    movimentacoes++;
                    j--;
                } else {
                    break;
                }
            }
            
            dadosOrdenados[j + 1] = chave;
            if (j + 1 != i) {
                movimentacoes++;
            }
        }
        
        terminar();
        return dadosOrdenados;
    }
    
    @Override
    public long getComparacoes() {
        return comparacoes;
    }
    
    @Override
    public long getMovimentacoes() {
        return movimentacoes;
    }
    
    private void iniciar() {
        inicio = System.nanoTime();
    }
    
    private void terminar() {
        termino = System.nanoTime();
    }
    
    @Override
    public double getTempoOrdenacao() {
        return (termino - inicio) / 1_000_000.0;
    }
}