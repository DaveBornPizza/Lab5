package Ex1;

public class BoletoPagamento implements PagamentoStrategy {
    @Override
    public void pagar(double preco) {
        System.out.printf("Compra no valor de R$%.2f efetuada com sucesso pelo boleto!%n", preco);
    }
}
