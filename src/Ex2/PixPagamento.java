package Ex2;

public class PixPagamento implements PagamentoStrategy {
    public void pagar(double preco) {
        System.out.printf("Compra no valor de R$%.2f efetuada com sucesso pelo pix!%n", preco);
    }
}
