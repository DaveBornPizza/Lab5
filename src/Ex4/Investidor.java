package Ex4;

import java.util.List;

public class Investidor implements Observer {
    private String nome;
    private List<Acao> acoes;     // Pelo enunciado, foi interpretado que cada investidor pode possuir várias ações
    private AcaoBroker acaoBroker;
    private double precoMinimo;
    private double precoMaximo;

    public Investidor(String n, List<Acao> ac, AcaoBroker acaoBr, double precoMin, double precoMax) {
        nome = n;
        acoes = ac;
        acaoBroker = acaoBr;
        precoMinimo = precoMin;
        precoMaximo = precoMax;
    }

    @Override
    public void update(Acao a) {
        if ((a.getPreco() >= precoMaximo) || (a.getPreco() <= precoMinimo)) {
            System.out.println("Limite atingido para a ação " + a.getNome() + ". Realizando venda:");
            acaoBroker.vende(a, this);
        }
    }

    public void adicionaAcao(Acao a) {
        acoes.add(a);
    }

    public void removeAcao(Acao a) {
        acoes.remove(a);
    }

    public String getNome() {
        return nome;
    }

    public void setPrecoMinimo(double p) {
        precoMinimo = p;
    }

    public void setPrecoMaximo(double p) {
        precoMaximo = p;
    }

}
