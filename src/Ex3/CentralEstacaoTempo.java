package Ex3;

import java.util.List;

public class CentralEstacaoTempo extends Sujeito{
    private double temperatura;
    private double umidade;
    private double rajadasVento;

    public CentralEstacaoTempo(List<Observer> lista, float t, float u, float r) {
        super(lista);
        temperatura = t;
        umidade = u;
        rajadasVento = r;
    }

    public void setMedicoes(double temp, double umi, double raj) {
        this.temperatura = temp;
        this.umidade = umi;
        this.rajadasVento = raj;
        super.notifyObservers(this.temperatura, this.umidade, this.rajadasVento);
    }
}
