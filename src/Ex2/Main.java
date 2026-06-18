package Ex2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        CarrinhoCompras carrinho = new CarrinhoCompras(new ArrayList<Item>());

        carrinho.adicionaItem(new Item("Sucrilhos", 9.99));
        carrinho.adicionaItem(new Item("Cebola", 0.30));
        carrinho.adicionaItem(new Item("Amaciante", 20.0));
        carrinho.adicionaItem(new Item("Miojo do aespa", 30.0));
        carrinho.adicionaItem(new Item("Sabão em pó", 10.0));
        carrinho.adicionaItem(new Item("Banana", 2.0));

        System.out.println(" ====== RESUMO DO CARRINHO ======\n");
        carrinho.exibirItens();
        System.out.println("=================================");

        double totalProdutos = carrinho.calculaTotal();
        carrinho.setFreteStrategy(new FreteSedex());
        double totalFrete = carrinho.calculaFrete();

        System.out.printf("Subtotal dos Itens: R$ %.2f%n", totalProdutos);
        System.out.printf("Valor do Frete:     R$ %.2f%n", totalFrete);
        System.out.println("=================================\n");

        System.out.println(" -> Processando pagamento dos produtos...");
        carrinho.setPagamentoStrategy(new CartaoPagamento());
        carrinho.realizaPagamento(); // Paga o valor total dos itens

        System.out.println("\n -> Processando pagamento do frete...");
        carrinho.setPagamentoStrategy(new PixPagamento());
        carrinho.realizaPagamentoFrete(); // Paga o valor total do frete

    }
}
