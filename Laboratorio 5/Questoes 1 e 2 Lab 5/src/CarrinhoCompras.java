import java.util.ArrayList;

public class CarrinhoCompras {

    private ArrayList<Item> itens = new ArrayList<>();

    public void adicionaItem(Item item) {
        itens.add(item);
    }

    public void removeItem(Item item) {
        itens.remove(item);
    }

    public double calculaTotal() {

        double total = 0;

        for(Item item : itens) {
            total += item.getPreco();
        }

        return total;
    }

    // Strategy:
    // o carrinho recebe qualquer estratégia de pagamento
    // e apenas delega a ela a responsabilidade de pagar.

    public void realizaPagamento(PagamentoStrategy estrategia) {

        estrategia.pagar(calculaTotal());

    }

    public double calculaFrete(FreteStrategy estrategia) {

        return estrategia.calculaFrete(calculaTotal());

    }



}
