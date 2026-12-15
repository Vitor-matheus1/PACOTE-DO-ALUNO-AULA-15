public class Main {
    public static void main(String[] args) {
        // Instanciando produtos (Exercício 03 e Desafio)
        Produto p1 = new Produto("Mouse Gamer RGB", 149.90, 15, "Periféricos");
        Produto p2 = new Produto("Teclado Mecânico Switch Blue", 289.90, 8, "Periféricos");
        Produto p3 = new Produto("Monitor 24\" 144Hz", 899.00, 4, "Monitores");

        // Instanciando 3 clientes (Exercício 09 e Desafio)
        Cliente c1 = new Cliente("Vitor Matheus", "vitor.araujo@email.com", "(51) 99999-1111", "111.222.333-44");
        Cliente c2 = new Cliente("Rafael Constantino", "rafael.c@email.com", "(51) 98888-2222", "222.333.444-55");
        Cliente c3 = new Cliente("Mariana Silva", "mariana.silva@email.com", "(51) 97777-3333", "333.444.555-66");

        System.out.println("--- CATÁLOGO INICIAL TECHSTORE ---");
        p1.exibirDetalhes();
        p2.exibirDetalhes();
        p3.exibirDetalhes();

        System.out.println("\n--- CLIENTES CADASTRADOS ---");
        c1.exibirDados();
        c2.exibirDados();
        c3.exibirDados();

        // Testando Setters
        p1.setPreco(139.90);
        c3.setTelefone("(51) 96666-4444");

        // Criando e processando pedidos (Desafio Avançado - Relacionamento entre objetos)
        System.out.println("\n--- PROCESSAMENTO DE PEDIDOS ---");
        Pedido pedido1 = new Pedido(1001, c1, p1, 2);
        if (pedido1.processarPedido()) {
            pedido1.exibirResumoPedido();
        }

        Pedido pedido2 = new Pedido(1002, c2, p3, 1);
        if (pedido2.processarPedido()) {
            pedido2.exibirResumoPedido();
        }

        System.out.println("\n--- ESTOQUE ATUALIZADO ---");
        p1.exibirDetalhes();
        p3.exibirDetalhes();
    }
}
