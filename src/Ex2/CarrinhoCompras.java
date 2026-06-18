package Ex2;

import java.util.List;

public class CarrinhoCompras {
    private List<Item> itens;
    private PagamentoStrategy pagamentoStrategy;
    private FreteStrategy freteStrategy;

    public CarrinhoCompras(List<Item> i) {
        itens = i;
    }

    public void adicionaItem(Item item) {
        itens.add(item);
    }

    public void removeItem(Item item) {
        itens.remove(item);
    }

    public double calculaTotal() {
        double acc = 0;
        for (Item i : this.itens) {
            acc += i.getPreco();
        }
        return acc;
    }

    public void setPagamentoStrategy(PagamentoStrategy pag) {
        this.pagamentoStrategy = pag;
    }
    public void setFreteStrategy(FreteStrategy frete) {
        this.freteStrategy = frete;
    }

    public void realizaPagamento() {
        double total = calculaTotal();
        pagamentoStrategy.pagar(total);
    }

    public void exibirItens() {
        for (Item i : itens) {
            i.exibirItem();
        }
    }

    public double calculaFrete() {
        double itensPreco = calculaTotal();
        int qtdItens = itens.size();
        return freteStrategy.calcula(itensPreco, qtdItens);
    }

    public void realizaPagamentoFrete() {
        double frete = calculaFrete();
        pagamentoStrategy.pagar(frete);
    }
}
