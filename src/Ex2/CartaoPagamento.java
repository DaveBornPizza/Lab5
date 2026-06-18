package Ex2;

public class CartaoPagamento implements PagamentoStrategy {
    @Override

    public void pagar(double preco) {
        System.out.printf("Compra no valor de R$%.2f efetuada com sucesso pelo cartão!%n", preco);
    }
}
