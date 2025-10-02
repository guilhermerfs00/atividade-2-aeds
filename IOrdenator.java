import java.util.Comparator;

/**
 * Interface para algoritmos de ordenação genéricos.
 * Define o contrato para classes que implementam algoritmos de ordenação.
 */
public interface IOrdenator<T extends Comparable<T>> {
    
    /**
     * Define o comparador a ser usado para ordenação.
     * @param comparador O comparador que define a ordem dos elementos
     */
    void setComparador(Comparator<T> comparador);
    
    /**
     * Ordena o array de dados usando o algoritmo implementado.
     * @param dados Array de elementos a serem ordenados
     * @return Array ordenado
     */
    T[] ordenar(T[] dados);
    
    /**
     * Retorna o número de comparações realizadas durante a ordenação.
     * @return Número de comparações
     */
    long getComparacoes();
    
    /**
     * Retorna o número de movimentações realizadas durante a ordenação.
     * @return Número de movimentações
     */
    long getMovimentacoes();
    
    /**
     * Retorna o tempo gasto na ordenação em milissegundos.
     * @return Tempo de ordenação em ms
     */
    double getTempoOrdenacao();
}