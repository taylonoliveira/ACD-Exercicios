public class Item {
    private Produto produto;
    private int quantidade;
    public Item(Produto produto, int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade inválida");
        this.produto = produto; this.quantidade = quantidade;
    }
    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public double subtotal() { return produto.getPreco() * quantidade; }
}
