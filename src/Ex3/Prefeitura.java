package Ex3;

public class Prefeitura implements Observer{
    public void update(double temperatura, double umidade, double rajadasVento) {
        System.out.println("Alerta da prefeitura: Umidade Uberlândia: " + umidade + "%....");
    }
}
