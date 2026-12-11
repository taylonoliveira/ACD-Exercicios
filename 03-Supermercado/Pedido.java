import java.util.ArrayList;
public class Pedido {
    private Cliente cliente;
    private ArrayList<Item> itens = new ArrayList<>();
    private TipoPagamento pagamento;
    public Pedido(Cliente cliente) { this.cliente = cliente; }
    public void adicionarItem(Produto produto, int quantidade) {
        if (pagamento != null) throw new IllegalStateException("Pedido já pago");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade inválida");
        int reservada = 0;
        for (Item i : itens) if (i.getProduto() == produto) reservada += i.getQuantidade();
        if (quantidade > produto.getQuantidadeEstoque() - reservada)
            throw new IllegalArgumentException("Estoque insuficiente");
        itens.add(new Item(produto, quantidade));
    }
    public double total() {
        double soma = 0;
        for (Item i : itens) soma += i.subtotal();
        return soma;
    }
    public void pagar(TipoPagamento forma) {
        if (forma == null || pagamento != null || itens.isEmpty()) throw new IllegalStateException("Pedido não pode ser pago");
        // Primeiro confere tudo, depois dá baixa no estoque.
        for (Item i : itens) {
            int qtd = 0;
            for (Item j : itens) if (j.getProduto() == i.getProduto()) qtd += j.getQuantidade();
            if (qtd > i.getProduto().getQuantidadeEstoque()) throw new IllegalStateException("Estoque insuficiente");
        }
        for (Item i : itens) i.getProduto().retirar(i.getQuantidade());
        pagamento = forma;
    }
    public Cliente getCliente() { return cliente; }
    public TipoPagamento getPagamento() { return pagamento; }
}
