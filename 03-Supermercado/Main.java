import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Produto[] produtos = {new Produto(Descricao.ARROZ, 6, 20), new Produto(Descricao.FEIJAO, 8, 20),
            new Produto(Descricao.FARINHA, 4, 20), new Produto(Descricao.LEITE, 5, 20)};
        Pedido pedido = null;
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("1 - Novo pedido | 2 - Realizar pagamento | 0 - Sair");
                if (!sc.hasNextLine()) break;
                try {
                    int op = Integer.parseInt(sc.nextLine());
                    if (op == 0) break;
                    if (op == 1) {
                        System.out.print("Nome: "); String nome = sc.nextLine();
                        System.out.print("CPF: "); String cpf = sc.nextLine();
                        pedido = new Pedido(new Cliente(nome, cpf));
                        while (true) {
                            for (int i = 0; i < produtos.length; i++)
                                System.out.println((i+1) + " - " + produtos[i].getDescricao() + " | R$ " + produtos[i].getPreco() + " | estoque: " + produtos[i].getQuantidadeEstoque());
                            System.out.print("Produto (0 encerra): ");
                            try {
                                int p = Integer.parseInt(sc.nextLine());
                                if (p == 0) break;
                                if (p < 1 || p > produtos.length) throw new IllegalArgumentException("Produto inválido");
                                System.out.print("Quantidade: ");
                                pedido.adicionarItem(produtos[p-1], Integer.parseInt(sc.nextLine()));
                            } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
                        }
                    } else if (op == 2) {
                        if (pedido == null || pedido.getPagamento() != null) { System.out.println("Não há pedido pendente"); continue; }
                        System.out.printf("Total: R$ %.2f%n", pedido.total());
                        System.out.print("1-DINHEIRO 2-CHEQUE 3-CARTAO: ");
                        int p = Integer.parseInt(sc.nextLine());
                        if (p < 1 || p > 3) throw new IllegalArgumentException("Pagamento inválido");
                        pedido.pagar(TipoPagamento.values()[p-1]);
                        System.out.println("Pago em " + pedido.getPagamento());
                    } else System.out.println("Opção inválida");
                } catch (IllegalArgumentException | IllegalStateException e) { System.out.println(e.getMessage()); }
            }
        }
    }
}
