package Ex2;

public class Item {
    private String nome;
    private double preco;

    public Item(String n, double p) {
        nome = n;
        preco = p;
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double p) {
        this.preco = p;
    }
    public void exibirItem() {
        System.out.printf("%-20s R$ %7.2f%n", nome, preco);
    }
}
