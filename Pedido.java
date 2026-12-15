public class Pedido {
    private int numero;
    private Cliente cliente;
    private Produto produto;
    private int quantidade;
    private double valorTotal;

    public Pedido(int numero, Cliente cliente, Produto produto, int quantidade) {
        this.numero = numero;
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.calcularValorTotal();
    }

    private void calcularValorTotal() {
        if (produto != null && quantidade > 0) {
            this.valorTotal = produto.getPreco() * quantidade;
        } else {
            this.valorTotal = 0.0;
        }
    }

    public boolean processarPedido() {
        if (produto.vender(quantidade)) {
            System.out.println("Pedido #" + numero + " confirmado com sucesso!");
            return true;
        } else {
            System.out.println("Falha no Pedido #" + numero + ": Estoque insuficiente para " + produto.getNome());
            return false;
        }
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void exibirResumoPedido() {
        System.out.println("=== RESUMO DO PEDIDO #" + numero + " ===");
        System.out.println("Cliente: " + cliente.getNome() + " (CPF: " + cliente.getCpf() + ")");
        System.out.println("Item: " + produto.getNome() + " x" + quantidade);
        System.out.printf("Valor Total: R$ %.2f%n", valorTotal);
        System.out.println("===============================");
    }
}
