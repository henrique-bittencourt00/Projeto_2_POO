public class ProdutoImportado extends Produto {
    private String paisOrigem;

    public String getPaisOrigem() {
        return paisOrigem;
    }

    public void setPaisOrigem(String paisOrigem) {
        this.paisOrigem = paisOrigem;
    }

    @Override
    public double calcularPrecoFinal() {
        double preco = getPrecoBase();
        return preco + (preco * 0.15);
    }
}