public class AeroportoUberlandia implements Observer {

    @Override
    public void atualizar(double temperatura,
                          double umidade,
                          double vento) {

        System.out.println("Aeroporto recebeu atualização.");

        System.out.println("Rajada de vento: " + vento + " km/h");

        if(vento > 60)
            System.out.println("Alerta para pousos e decolagens.");

    }

}