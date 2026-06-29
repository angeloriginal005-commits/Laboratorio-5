public class CartaoPagamento implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {

        System.out.println("Pagamento via Cartão de Crédito.");
        System.out.println("Valor: R$ " + valor);

    }

}
