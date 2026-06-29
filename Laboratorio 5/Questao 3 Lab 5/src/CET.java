import java.util.ArrayList;

public class CET {

    private ArrayList<Observer> observadores = new ArrayList<>();

    private double temperatura;
    private double umidade;
    private double vento;

    public void adicionarObserver(Observer o) {
        observadores.add(o);
    }

    public void removerObserver(Observer o) {
        observadores.remove(o);
    }

    public void notificarObservers() {

        for (Observer o : observadores) {
            o.atualizar(temperatura, umidade, vento);
        }

    }

    public void setMedidas(double temperatura,
                           double umidade,
                           double vento) {

        this.temperatura = temperatura;
        this.umidade = umidade;
        this.vento = vento;

        notificarObservers();

    }

}