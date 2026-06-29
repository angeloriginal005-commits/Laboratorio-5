public class PixPagamento implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {

        System.out.println("Pagamento via Pix.");
        System.out.println("Valor: R$ " + valor);

    }

}
