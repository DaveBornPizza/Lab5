package Ex3;

public class Aeroporto implements Observer {
    public void update(double temperatura, double umidade, double rajadasVento) {
        System.out.println("Alerta do aeroporto: Rajadas de vento à " + rajadasVento + " km/h....");
    }
}
