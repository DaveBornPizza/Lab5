package Ex4;

import java.util.List;

public class Acao extends Sujeito {
    private String nome;
    private List<Investidor> investidores;
    private double preco;

    public Acao(List<Observer> invs, String n) {
        super(invs);
        nome = n;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double p) {
        preco = p;
        notifyObservers(this);
    }
}
