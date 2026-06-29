public class PrefeituraUberlandia implements Observer {

    @Override
    public void atualizar(double temperatura,
                          double umidade,
                          double vento) {

        System.out.println("Prefeitura recebeu atualização.");

        System.out.println("Umidade: " + umidade + "%");

        if(umidade < 30)
            System.out.println("Emitir alerta de baixa umidade.");

    }

}
