import java.util.Comparator;

/**
 * Implementação do algoritmo de ordenação Merge Sort.
 */
public class Mergesort<T extends Comparable<T>> implements IOrdenator<T> {
    
    private Comparator<T> comparador;
    private long comparacoes;
    private long movimentacoes;
    private long inicio;
    private long termino;
    
    public Mergesort() {
        this.comparacoes = 0;
        this.movimentacoes = 0;
        setComparador(T::compareTo);
    }
    
    public Mergesort(Comparator<T> comparador) {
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
        
        mergeSort(dadosOrdenados, 0, dadosOrdenados.length - 1);
        
        terminar();
        return dadosOrdenados;
    }
    
    private void mergeSort(T[] arr, int esquerda, int direita) {
        if (esquerda < direita) {
            int meio = esquerda + (direita - esquerda) / 2;
            
            mergeSort(arr, esquerda, meio);
            mergeSort(arr, meio + 1, direita);
            merge(arr, esquerda, meio, direita);
        }
    }
    
    private void merge(T[] arr, int esquerda, int meio, int direita) {
        int n1 = meio - esquerda + 1;
        int n2 = direita - meio;
        
        @SuppressWarnings("unchecked")
        T[] arrayEsquerda = (T[]) new Comparable[n1];
        @SuppressWarnings("unchecked")
        T[] arrayDireita = (T[]) new Comparable[n2];
        
        // Copia dados para arrays temporários
        for (int i = 0; i < n1; i++) {
            arrayEsquerda[i] = arr[esquerda + i];
            movimentacoes++;
        }
        for (int j = 0; j < n2; j++) {
            arrayDireita[j] = arr[meio + 1 + j];
            movimentacoes++;
        }
        
        // Merge dos arrays temporários
        int i = 0, j = 0;
        int k = esquerda;
        
        while (i < n1 && j < n2) {
            comparacoes++;
            if (comparador.compare(arrayEsquerda[i], arrayDireita[j]) <= 0) {
                arr[k] = arrayEsquerda[i];
                i++;
            } else {
                arr[k] = arrayDireita[j];
                j++;
            }
            movimentacoes++;
            k++;
        }
        
        // Copia os elementos restantes de arrayEsquerda, se houver
        while (i < n1) {
            arr[k] = arrayEsquerda[i];
            movimentacoes++;
            i++;
            k++;
        }
        
        // Copia os elementos restantes de arrayDireita, se houver
        while (j < n2) {
            arr[k] = arrayDireita[j];
            movimentacoes++;
            j++;
            k++;
        }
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