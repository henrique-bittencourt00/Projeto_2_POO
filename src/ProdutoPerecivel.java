public class ProdutoPerecivel extends Produto{
    public String dataValidade;

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }

    @Override
    public double calcularPrecoFinal() {
        double preco = getPrecoBase();
        return preco - (preco * 0.2);
    }
}
