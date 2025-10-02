import java.util.Comparator;

/**
 * Implementação do algoritmo de ordenação Bubble Sort (Bolha).
 */
public class Bolha<T extends Comparable<T>> implements IOrdenator<T> {
    
    private Comparator<T> comparador;
    private long comparacoes;
    private long movimentacoes;
    private long inicio;
    private long termino;
    
    public Bolha() {
        this.comparacoes = 0;
        this.movimentacoes = 0;
        setComparador(T::compareTo);
    }
    
    public Bolha(Comparator<T> comparador) {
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
            boolean trocou = false;
            for (int j = 0; j < n - i - 1; j++) {
                comparacoes++;
                if (comparador.compare(dadosOrdenados[j], dadosOrdenados[j + 1]) > 0) {
                    swap(dadosOrdenados, j, j + 1);
                    trocou = true;
                }
            }
            if (!trocou) {
                break; // Se não houve troca, o array já está ordenado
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