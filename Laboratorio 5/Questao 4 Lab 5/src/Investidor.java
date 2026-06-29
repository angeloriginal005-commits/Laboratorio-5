public class Investidor implements Observer {

    private double limiteMinimo;
    private double limiteMaximo;

    private AcaoBroker broker;

    public Investidor(double minimo,
                      double maximo,
                      AcaoBroker broker) {

        this.limiteMinimo = minimo;
        this.limiteMaximo = maximo;
        this.broker = broker;

    }

    @Override
    public void atualizar(double preco) {

        System.out.println("Preço atualizado: " + preco);

        if(preco >= limiteMaximo) {

            System.out.println("Preço máximo atingido.");
            broker.vender();

        }

        if(preco <= limiteMinimo) {

            System.out.println("Preço mínimo atingido.");
            broker.comprar();

        }

    }

}