import java.util.ArrayList;

public class Acao {

    private double preco;

    private ArrayList<Observer> investidores =
            new ArrayList<>();

    public void adicionarObserver(Observer o) {
        investidores.add(o);
    }

    public void removerObserver(Observer o) {
        investidores.remove(o);
    }

    public void notificarObservers() {

        for(Observer o : investidores) {
            o.atualizar(preco);
        }

    }

    public void setPreco(double preco) {

        this.preco = preco;

        notificarObservers();

    }

}
