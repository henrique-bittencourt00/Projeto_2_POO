public class ProdutoNacional extends Produto {
    private String fabricate;

    public String getFabricate() {
        return fabricate;
    }

    public void setFabricate(String fabricate) {
        this.fabricate = fabricate;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase();

    }
}