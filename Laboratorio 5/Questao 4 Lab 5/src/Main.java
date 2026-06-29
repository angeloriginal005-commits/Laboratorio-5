public class Main {

    public static void main(String[] args) {

        Acao acao = new Acao();

        AcaoBroker broker = new AcaoBroker();

        Investidor joao =
                new Investidor(20,40,broker);

        acao.adicionarObserver(joao);

        acao.setPreco(30);

        acao.setPreco(45);

        acao.setPreco(18);

    }

}