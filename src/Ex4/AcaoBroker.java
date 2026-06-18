package Ex4;

public class AcaoBroker {
    public void compra(Acao a, Investidor inv) {
        a.addObserver(inv);
        inv.adicionaAcao(a);
        System.out.println("Compra da ação " + a.getNome() + " realizada com sucesso para o investidor " + inv.getNome());
    }
    public void vende(Acao a, Investidor inv) {
        a.removeObserver(inv);
        inv.removeAcao(a);
        System.out.println("Venda da ação " + a.getNome() + " realizada com sucesso para o investidor " + inv.getNome());
    }
}
