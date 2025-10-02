import java.util.Comparator;

/**
 * Implementação do algoritmo de ordenação Selection Sort (Seleção).
 */
public class Selecao<T extends Comparable<T>> implements IOrdenator<T> {
    
    private Comparator<T> comparador;
    private long comparacoes;
    private long movimentacoes;
    private long inicio;
    private long termino;
    
    public Selecao() {
        this.comparacoes = 0;
        this.movimentacoes = 0;
        setComparador(T::compareTo);
    }
    
    public Selecao(Comparator<T> comparador) {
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
        
        int n = dadosOrdenados.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            
            // Encontra o menor elemento no subarray não ordenado
            for (int j = i + 1; j < n; j++) {
                comparacoes++;
                if (comparador.compare(dadosOrdenados[j], dadosOrdenados[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            
            // Troca o menor elemento encontrado com o primeiro elemento
            if (minIndex != i) {
                swap(dadosOrdenados, i, minIndex);
            }
        }
        
        terminar();
        return dadosOrdenados;
    }
    
    private void swap(T[] dados, int i, int j) {
        movimentacoes++;
        T temp = dados[i];
        dados[i] = dados[j];
        dados[j] = temp;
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