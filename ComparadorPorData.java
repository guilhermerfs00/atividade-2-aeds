import java.util.Comparator;

/**
 * Comparador para ordenar pedidos por data.
 * Em caso de empate na data, usa o código identificador do pedido como critério de desempate.
 */
public class ComparadorPorData implements Comparator<Pedido> {
    
    @Override
    public int compare(Pedido p1, Pedido p2) {
        int resultadoData = p1.getDataPedido().compareTo(p2.getDataPedido());
        
        if (resultadoData == 0) {
            // Em caso de empate na data, usa o código do pedido como desempate
            return Integer.compare(p1.getIdPedido(), p2.getIdPedido());
        }
        
        return resultadoData;
    }
}