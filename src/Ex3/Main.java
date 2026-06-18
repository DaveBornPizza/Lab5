package Ex3;

import java.util.ArrayList;

public class Main {
    public static void main (String[] args) {
        System.out.println("--- Inicializando o Sistema Meteorológico --- \n");
        CentralEstacaoTempo cet = new CentralEstacaoTempo(new ArrayList<>(), 25.0f, 60.0f, 15.0f);

        Prefeitura prefeituraUberlandia = new Prefeitura();
        Aeroporto aeroportoUberlandia = new Aeroporto();

        cet.addObserver(prefeituraUberlandia);
        cet.addObserver(aeroportoUberlandia);

        System.out.println("## Nova leitura da estação: Tempo mudou!");
        cet.setMedicoes(28.5, 35.0, 45.2);
    }
}
