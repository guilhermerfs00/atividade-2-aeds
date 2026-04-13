import java.nio.charset.Charset;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

public class App {

	/** Nome do arquivo de dados. O arquivo deve estar localizado na raiz do projeto */
    static String nomeArquivoDados;
    
    /** Scanner para leitura de dados do teclado */
    static Scanner teclado;

    /** Vetor de produtos cadastrados */
    static Produto[] produtosCadastrados;

    /** Quantidade de produtos cadastrados atualmente no vetor */
    static int quantosProdutos = 0;

    /** Vetor de pedidos cadastrados */
    static Pedido[] pedidosCadastrados;
    
    /** Vetor de pedidos ordenados pela data do pedido */
    static Pedido[] pedidosOrdenadosPorData;
    
    /** Quantidade de pedidos cadastrados atualmente no vetor */
    static int quantPedidos = 0;
    
    static IOrdenator<Pedido> ordenador;
    
    static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    /** Gera um efeito de pausa na CLI. Espera por um enter para continuar */
    static void pausa() {
        System.out.println("Digite enter para continuar...");
        teclado.nextLine();
    }

    /** Cabeçalho principal da CLI do sistema */
    static void cabecalho() {
        System.out.println("AEDs II COMÉRCIO DE COISINHAS");
        System.out.println("=============================");
    }
    
    static <T extends Number> T lerOpcao(String mensagem, Class<T> classe) {
        
    	T valor;
        
    	System.out.println(mensagem);
    	try {
            valor = classe.getConstructor(String.class).newInstance(teclado.nextLine());
        } catch (InstantiationException | IllegalAccessException | IllegalArgumentException 
        		| InvocationTargetException | NoSuchMethodException | SecurityException e) {
            return null;
        }
        return valor;
    }
    
    /**
     * Lê os dados de um arquivo-texto e retorna um vetor de produtos. Arquivo-texto no formato
     * N  (quantidade de produtos) <br/>
     * tipo;descrição;preçoDeCusto;margemDeLucro;[dataDeValidade] <br/>
     * Deve haver uma linha para cada um dos produtos. Retorna um vetor vazio em caso de problemas com o arquivo.
     * @param nomeArquivoDados Nome do arquivo de dados a ser aberto.
     * @return Um vetor com os produtos carregados, ou vazio em caso de problemas de leitura.
     */
    static Produto[] lerProdutos(String nomeArquivoDados) {
    	
    	Scanner arquivo = null;
    	int numProdutos;
    	String linha;
    	Produto produto;
    	Produto[] produtosCadastrados;
    	
    	try {
    		arquivo = new Scanner(new File(nomeArquivoDados), Charset.forName("UTF-8"));
    		
    		numProdutos = Integer.parseInt(arquivo.nextLine());
    		produtosCadastrados = new Produto[numProdutos];
    		
    		for (int i = 0; i < numProdutos; i++) {
    			linha = arquivo.nextLine();
    			produto = Produto.criarDoTexto(linha);
    			produtosCadastrados[i] = produto;
    		}
    		quantosProdutos = numProdutos;
    		
    	} catch (IOException excecaoArquivo) {
    		produtosCadastrados = null;
    	} finally {
    		if (arquivo != null) arquivo.close();
    	}
    	
    	return produtosCadastrados;
    }
    
    /**
     * Lê os dados de um arquivo-texto e retorna um vetor de pedidos. Arquivo-texto no formato
     * N  (quantidade de pedidos) <br/>
     * dataDoPedido;formaDePagamento;descrições dos produtos do pedido <br/>
     * Deve haver uma linha para cada um dos pedidos. Retorna um vetor vazio em caso de problemas com o arquivo.
     * @param nomeArquivoDados Nome do arquivo de dados a ser aberto.
     * @return Um vetor com os pedidos carregados, ou vazio em caso de problemas de leitura.
     */
    static Pedido[] lerPedidos(String nomeArquivoDados) {
    	
    	Pedido[] pedidosCadastrados;
    	Scanner arquivo = null;
    	int numPedidos;
    	String linha;
    	Pedido pedido;
    	
    	try {
    		arquivo = new Scanner(new File(nomeArquivoDados), Charset.forName("UTF-8"));
    		
    		numPedidos = Integer.parseInt(arquivo.nextLine());
    		pedidosCadastrados = new Pedido[numPedidos];
    		
    		for (int i = 0; i < numPedidos; i++) {
    			linha = arquivo.nextLine();
    			pedido = criarPedido(linha);
    			pedidosCadastrados[i] = pedido;
    		}
    		quantPedidos = numPedidos;
    		
    	} catch (IOException excecaoArquivo) {
    		pedidosCadastrados = null;
    	} finally {
    		if (arquivo != null) arquivo.close();
    	}
    	
    	return pedidosCadastrados;
    }
    
    private static Pedido criarPedido(String dados) {
    	
    	String[] dadosPedido;
    	DateTimeFormatter formatoData;
    	LocalDate dataDoPedido;
    	int formaDePagamento;
    	Pedido pedido;
    	Produto produto;
    	
    	dadosPedido = dados.split(";");
    	
    	formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    	dataDoPedido = LocalDate.parse(dadosPedido[0], formatoData);
    	
    	formaDePagamento = Integer.parseInt(dadosPedido[1]);
    	
    	pedido = new Pedido(dataDoPedido, formaDePagamento);
    	
    	for (int i = 2; i < dadosPedido.length; i++) {
    		produto = pesquisarProduto(dadosPedido[i]);
    		pedido.incluirProduto(produto);
    	}
    	return pedido;
    }
    
    /** Localiza um produto no vetor de produtos cadastrados, a partir do nome de produto passado como parâmetro para esse método. 
     *  A busca não é sensível ao caso.
     *  @param pesquisado Nome do produto a ser pesquisado no vetor de produtos cadastrados. 
     *  @return O produto encontrado ou null, caso o produto não tenha sido localizado no vetor de produtos cadastrados.
     */
    static Produto pesquisarProduto(String pesquisado) {
        
    	Produto produto = null;
    	Boolean localizado = false;
    	
    	for (int i = 0; (i < quantosProdutos && !localizado); i++) {
        	if (produtosCadastrados[i].getDescricao().equals(pesquisado)) {
        		produto = produtosCadastrados[i];
        		localizado = true;
        	}
        }
        
        if (!localizado) {
        	return null;
        } else {
        	return(produto);
        }     
    }
    
    /** Imprime o menu principal, lê a opção do usuário e a retorna (int).
     * @return Um inteiro com a opção do usuário.
    */
    static int menu() {
        cabecalho();
        System.out.println("1 - Procurar por pedidos realizados em uma data");
        System.out.println("2 - Ordenar pedidos");
        System.out.println("3 - Embaralhar pedidos");
        System.out.println("4 - Listar todos os pedidos");
        System.out.println("0 - Finalizar");
        
        return lerOpcao("Digite sua opção: ", Integer.class);
    }
    
    /** Localiza pedidos no vetor de pedidos, a partir da data do pedido informada pelo usuário,
     *  e imprime seus dados.
     *  O método solicita ao usuário a data desejada (no formato dd/MM/yyyy),
     *  e, em seguida, realiza a busca  
     *  por todos os pedidos que correspondem à data informada.
     *  A busca é otimizada pela ordenação prévia do vetor de pedidos por data.
     *  Em caso de não encontrar nenhum pedido, imprime uma mensagem padrão */
    static void localizarPedidosPorData() {
        
        cabecalho();
        System.out.println("=== LOCALIZAÇÃO DE PEDIDOS POR DATA ===\n");
        
        // Solicitar a data ao usuário
        System.out.print("Digite a data (dd/MM/yyyy): ");
        String dataStr = teclado.nextLine();
        
        try {
            LocalDate dataProcurada = LocalDate.parse(dataStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            
            // Verificar se temos pedidos ordenados por data disponíveis
            if (pedidosOrdenadosPorData == null || pedidosOrdenadosPorData.length == 0) {
                System.out.println("Criando ordenação otimizada por data...");
                
                // Criar uma cópia dos pedidos e ordená-los por data
                pedidosOrdenadosPorData = new Pedido[quantPedidos];
                System.arraycopy(pedidosCadastrados, 0, pedidosOrdenadosPorData, 0, quantPedidos);
                
                // Usar heapsort com comparador por data para ordenação
                IOrdenator<Pedido> ordenadorData = new Heapsort<>();
                ordenadorData.setComparador(new ComparadorPorData());
                pedidosOrdenadosPorData = ordenadorData.ordenar(pedidosOrdenadosPorData);
                
                System.out.printf("Ordenação concluída em %.2f ms%n%n", ordenadorData.getTempoOrdenacao());
            }
            
            // Realizar busca binária otimizada
            List<Pedido> pedidosEncontrados = buscarPedidosPorData(dataProcurada);
            
            // Exibir resultados
            if (pedidosEncontrados.isEmpty()) {
                System.out.println("Nenhum pedido encontrado para a data " + dataStr);
            } else {
                System.out.printf("Encontrado(s) %d pedido(s) para a data %s:%n%n", 
                                pedidosEncontrados.size(), dataStr);
                
                for (int i = 0; i < pedidosEncontrados.size(); i++) {
                    System.out.printf("%02d - %s%n%n", (i + 1), pedidosEncontrados.get(i).toString());
                }
            }
            
        } catch (Exception e) {
            System.out.println("Formato de data inválido. Use o formato dd/MM/yyyy.");
        }
    }
    
    /**
     * Busca pedidos por data usando busca binária no array ordenado.
     * @param dataProcurada Data a ser procurada
     * @return Lista de pedidos encontrados na data
     */
    private static List<Pedido> buscarPedidosPorData(LocalDate dataProcurada) {
        List<Pedido> encontrados = new ArrayList<>();
        
        // Encontrar o primeiro pedido com a data usando busca binária
        int indice = buscaBinariaData(dataProcurada);
        
        if (indice != -1) {
            // Encontrar todos os pedidos com a mesma data
            // Primeiro, voltar para o início dos pedidos com esta data
            int inicio = indice;
            while (inicio > 0 && pedidosOrdenadosPorData[inicio - 1].getDataPedido().equals(dataProcurada)) {
                inicio--;
            }
            
            // Depois, avançar coletando todos os pedidos com esta data
            int atual = inicio;
            while (atual < pedidosOrdenadosPorData.length && 
                   pedidosOrdenadosPorData[atual].getDataPedido().equals(dataProcurada)) {
                encontrados.add(pedidosOrdenadosPorData[atual]);
                atual++;
            }
        }
        
        return encontrados;
    }
    
    /**
     * Realiza busca binária por data no array de pedidos ordenados.
     * @param dataProcurada Data a ser procurada
     * @return Índice de um pedido com a data procurada, ou -1 se não encontrado
     */
    private static int buscaBinariaData(LocalDate dataProcurada) {
        int esquerda = 0;
        int direita = pedidosOrdenadosPorData.length - 1;
        
        while (esquerda <= direita) {
            int meio = esquerda + (direita - esquerda) / 2;
            LocalDate dataMeio = pedidosOrdenadosPorData[meio].getDataPedido();
            
            int comparacao = dataMeio.compareTo(dataProcurada);
            
            if (comparacao == 0) {
                return meio; // Encontrou
            } else if (comparacao < 0) {
                esquerda = meio + 1;
            } else {
                direita = meio - 1;
            }
        }
        
        return -1; // Não encontrado
    }
    
    static int exibirMenuOrdenadores() {
        cabecalho();
        System.out.println("1 - Bolha");
        System.out.println("2 - Inserção"); 
        System.out.println("3 - Seleção"); 
        System.out.println("4 - Mergesort"); 
        System.out.println("5 - Heapsort"); 
        System.out.println("0 - Finalizar");
       
        return lerOpcao("Digite sua opção: ", Integer.class);
    }
    
    static int exibirMenuComparadores() {
        cabecalho();
        System.out.println("1 - Por código");
        System.out.println("2 - Por data");
        System.out.println("3 - Por valor");
        
        return lerOpcao("Digite sua opção: ", Integer.class);
    }
    
    /** Ordena o vetor de pedidos cadastrados empregando um método de ordenação selecionado pelo
     *  usuário, dentre os seguintes: bolha, seleção, inserção, mergesort e heapsort.
     *  O usuário também escolhe um critério de ordenação, a saber: por código, data ou valor do pedido. 
     *  O método interage com o usuário por meio de menus e aplica 
     *  a ordenação escolhida. 
     *  Se o critério de ordenação escolhido for a data do pedido, em caso de empate, o critério de 
     *  desempate é o código identificador do pedido.
     *  Se o critério de ordenação escolhido for o valor final do pedido, em caso de empate, o critério de 
     *  desempate é a quantidade de produtos no pedido. Em caso de novo empate, o critério de 
     *  desempate é o código identificador do pedido.
     *  Ao final, exibe o tempo total gasto no processo de ordenação, em ms. */
    static void ordenarPedidos(){
    	
    	cabecalho();
    	System.out.println("=== ORDENAÇÃO DE PEDIDOS ===\n");
    	
    	// Menu para escolher o algoritmo de ordenação
    	int opcaoOrdenador = exibirMenuOrdenadores();
    	if (opcaoOrdenador == 0) return;
    	
    	// Menu para escolher o critério de ordenação
    	int opcaoComparador = exibirMenuComparadores();
    	if (opcaoComparador < 1 || opcaoComparador > 3) return;
    	
    	// Configurar o algoritmo de ordenação
    	switch (opcaoOrdenador) {
    		case 1 -> ordenador = new Bolha<>();
    		case 2 -> ordenador = new Insercao<>();
    		case 3 -> ordenador = new Selecao<>();
    		case 4 -> ordenador = new Mergesort<>();
    		case 5 -> ordenador = new Heapsort<>();
    		default -> {
    			System.out.println("Opção inválida!");
    			return;
    		}
    	}
    	
    	// Configurar o comparador
    	switch (opcaoComparador) {
    		case 1 -> ordenador.setComparador(new ComparadorPorCodigo());
    		case 2 -> ordenador.setComparador(new ComparadorPorData());
    		case 3 -> ordenador.setComparador(new ComparadorPorValor());
    	}
    	
    	// Fazer uma cópia do array para não alterar o original
    	Pedido[] pedidosParaOrdenar = new Pedido[quantPedidos];
    	System.arraycopy(pedidosCadastrados, 0, pedidosParaOrdenar, 0, quantPedidos);
    	
    	// Realizar a ordenação
    	System.out.println("\nIniciando ordenação...");
    	Pedido[] pedidosOrdenados = ordenador.ordenar(pedidosParaOrdenar);
    	
    	// Atualizar o array principal com os dados ordenados
    	System.arraycopy(pedidosOrdenados, 0, pedidosCadastrados, 0, quantPedidos);
    	
    	// Exibir estatísticas da ordenação
    	System.out.println("\n=== ESTATÍSTICAS DA ORDENAÇÃO ===");
    	System.out.printf("Tempo de ordenação: %.2f ms%n", ordenador.getTempoOrdenacao());
    	System.out.printf("Número de comparações: %d%n", ordenador.getComparacoes());
    	System.out.printf("Número de movimentações: %d%n", ordenador.getMovimentacoes());
    	System.out.println("Ordenação concluída com sucesso!");
    }

    static void embaralharPedidos(){
        Collections.shuffle(Arrays.asList(pedidosCadastrados));
    }

    /** Lista todos os pedidos cadastrados, numerados, um por linha */
    static void listarTodosOsPedidos() {
    	
        cabecalho();
        System.out.println("\nPedidos cadastrados: ");
        for (int i = 0; i < quantPedidos; i++) {
        	System.out.println(String.format("%02d - %s\n", (i + 1), pedidosCadastrados[i].toString()));
        }
    }
    
    public static void main(String[] args) throws java.io.UnsupportedEncodingException {
		
    	System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
    	teclado = new Scanner(System.in, Charset.forName("UTF-8"));
        
    	nomeArquivoDados = "produtos.txt";
        produtosCadastrados = lerProdutos(nomeArquivoDados);
       
        String nomeArquivoPedidos = "pedidos.txt";
        pedidosCadastrados = lerPedidos(nomeArquivoPedidos);
        
        int opcao = -1;
      
        do{
        	opcao = menu();
            switch (opcao) {
                case 1 -> localizarPedidosPorData();
                case 2 -> ordenarPedidos();
                case 3 -> embaralharPedidos();
                case 4 -> listarTodosOsPedidos();
                case 0 -> System.out.println("FLW VLW OBG VLT SMP.");
            }
            pausa();
        } while (opcao != 0);       

        teclado.close();    
    }
}
