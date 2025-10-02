import java.util.Comparator;

/**
 * Comparador para ordenar pedidos por código (ID).
 * Em caso de empate, não há critério de desempate adicional.
 */
public class ComparadorPorCodigo implements Comparator<Pedido> {
    
    @Override
    public int compare(Pedido p1, Pedido p2) {
        return Integer.compare(p1.getIdPedido(), p2.getIdPedido());
    }
}