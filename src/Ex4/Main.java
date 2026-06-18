package Ex4;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Inicializando o Sistema de Ações (Broker/Observer) --- \n");

        AcaoBroker broker = new AcaoBroker();

        Investidor investidor = new Investidor("João Silva", new ArrayList<>(), broker, 20.0, 100.0);

        Acao petr4 = new Acao(new ArrayList<>(), "PETR4");
        Acao vale3 = new Acao(new ArrayList<>(), "VALE3");

        petr4.setPreco(50.0);
        vale3.setPreco(75.0);

        System.out.println("\n## Registrando compras no Broker...");
        broker.compra(petr4, investidor);
        broker.compra(vale3, investidor);

        System.out.println("\n## Simulação 1: Preço da PETR4 subiu, mas continua na faixa segura...");
        petr4.setPreco(85.0); // Nada deve acontecer além da mudança de preço interna

        System.out.println("\n## Simulação 2: Preço da VALE3 disparou e atingiu o limite MÁXIMO (R$ 100.0)...");
        vale3.setPreco(105.0); // Deve disparar o gatilho de venda automática e se desvincular

        System.out.println("\n## Simulação 3: Preço da PETR4 despencou e atingiu o limite MÍNIMO (R$ 20.0)...");
        petr4.setPreco(15.0); // Deve disparar o gatilho de venda automática por alcançar o limite mínimo
    }
}
