public class Sedex implements FreteStrategy {

    @Override
    public double calculaFrete(double valorCompra) {

        return valorCompra * 0.15;

    }

}