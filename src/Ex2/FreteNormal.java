package Ex2;

public class FreteNormal implements FreteStrategy{
    @Override
    public double calcula(double totalProdutos, int qtdItens) {
        // Exemplo de cálculo para Frete Normal
        return (totalProdutos / (qtdItens * 4)) + (0.05 * qtdItens);
    }
}
