package Ex2;

public class FreteSedex implements FreteStrategy{
    @Override
    public double calcula(double totalProdutos, int qtdItens) {
        // Sedex é mais caro e tem uma taxa fixa maior
        return (totalProdutos / (qtdItens * 3)) + 5.0;
    }
}
