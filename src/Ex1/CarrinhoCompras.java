package Ex1;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompras {
    private List<Item> itens;
    private PagamentoStrategy pagamentoStrategy;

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

    public void realizaPagamento() {
        double total = calculaTotal();
        pagamentoStrategy.pagar(total);
    }

    public void exibirItens() {
        for (Item i : itens) {
            i.exibirItem();
        }
    }

}
