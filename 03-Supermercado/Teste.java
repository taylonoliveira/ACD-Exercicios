public class Teste {
    public static void main(String[] args) {
        Produto p = new Produto(Descricao.ARROZ, 6, 10);
        Pedido pedido = new Pedido(new Cliente("Ana", "000"));
        pedido.adicionarItem(p, 2); pedido.adicionarItem(p, 3);
        if (pedido.total() != 30 || p.getQuantidadeEstoque() != 10) throw new AssertionError();
        try { pedido.adicionarItem(p, 6); throw new AssertionError(); } catch (IllegalArgumentException e) { }
        pedido.pagar(TipoPagamento.CARTAO);
        if (p.getQuantidadeEstoque() != 5 || pedido.getPagamento() != TipoPagamento.CARTAO) throw new AssertionError();
        try { pedido.pagar(TipoPagamento.CHEQUE); throw new AssertionError(); } catch (IllegalStateException e) { }
        System.out.println("Testes OK");
    }
}
