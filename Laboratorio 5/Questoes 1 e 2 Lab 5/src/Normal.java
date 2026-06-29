public class Normal implements FreteStrategy {

    @Override
    public double calculaFrete(double valorCompra) {

        return valorCompra * 0.05;

    }

}
