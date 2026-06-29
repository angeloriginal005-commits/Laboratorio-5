public class Main {

    public static void main(String[] args) {

        CET cet = new CET();

        PrefeituraUberlandia prefeitura =
                new PrefeituraUberlandia();

        AeroportoUberlandia aeroporto =
                new AeroportoUberlandia();

        cet.adicionarObserver(prefeitura);
        cet.adicionarObserver(aeroporto);

        cet.setMedidas(28,25,70);

    }

}