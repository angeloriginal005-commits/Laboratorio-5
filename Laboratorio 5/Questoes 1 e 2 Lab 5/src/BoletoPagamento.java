public class BoletoPagamento implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {

        System.out.println("Pagamento via Boleto.");
        System.out.println("Valor: R$ " + valor);

    }

}
