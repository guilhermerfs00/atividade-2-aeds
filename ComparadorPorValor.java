import java.util.Comparator;

/**
 * Comparador para ordenar pedidos por valor final.
 * Em caso de empate no valor, usa a quantidade de produtos como critério de desempate.
 * Em caso de novo empate, usa o código identificador do pedido.
 */
public class ComparadorPorValor implements Comparator<Pedido> {
    
    @Override
    public int compare(Pedido p1, Pedido p2) {
        int resultadoValor = Double.compare(p1.valorFinal(), p2.valorFinal());
        
        if (resultadoValor == 0) {
            // Em caso de empate no valor, usa a quantidade de produtos
            int resultadoQuantidade = Integer.compare(p1.getQuantosProdutos(), p2.getQuantosProdutos());
            
            if (resultadoQuantidade == 0) {
                // Em caso de novo empate, usa o código do pedido
                return Integer.compare(p1.getIdPedido(), p2.getIdPedido());
            }
            
            return resultadoQuantidade;
        }
        
        return resultadoValor;
    }
}