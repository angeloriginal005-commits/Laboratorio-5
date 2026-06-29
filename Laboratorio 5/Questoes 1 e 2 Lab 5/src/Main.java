public class Main {

    public static void main(String[] args) {

        CarrinhoCompras carrinho = new CarrinhoCompras();

        carrinho.adicionaItem(new Item("Notebook",3500));
        carrinho.adicionaItem(new Item("Mouse",150));

        System.out.println("Total = " + carrinho.calculaTotal());

        System.out.println("Frete Sedex = " +
                carrinho.calculaFrete(new Sedex()));

        System.out.println("Frete Normal = " +
                carrinho.calculaFrete(new Normal()));

        carrinho.realizaPagamento(new PixPagamento());
    }

}