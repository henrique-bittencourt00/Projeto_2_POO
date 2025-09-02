//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProdutoPerecivel cafe = new ProdutoPerecivel();
        cafe.setCategoria("Alimento");
        cafe.setNome("Café");
        cafe.setCodigoBarras("3721873812738217");
        cafe.setPrecoBase(29.00);

        System.out.printf("\n Nome : " + cafe.getNome() + "\n Categoria : " + cafe.getCategoria() + "\n CodigoBarras : " + cafe.getCodigoBarras() + "\n PrecoBase : " + cafe.getPrecoBase() + "\n PrecoFinal : " + cafe.calcularPrecoFinal());

        ProdutoNacional blusa = new ProdutoNacional();
        blusa.setNome("Blusa");
        blusa.setCategoria("Roupa");
        blusa.setCodigoBarras("6372647647467264");
        blusa.setPrecoBase(60.00);

        System.out.printf("\n\n Nome : " + blusa.getNome() + "\n Categoria : " + blusa.getCategoria() + "\n CodigoBarras : " + blusa.getCodigoBarras() + "\n PrecoBase : " + blusa.getPrecoBase() + "\n PrecoFinal : " + blusa.calcularPrecoFinal());

        ProdutoImportado celular = new ProdutoImportado();
        celular.setNome("Iphone");
        celular.setCategoria("Eletronicos");
        celular.setCodigoBarras("78474878247874733");
        celular.setPrecoBase(8000);

        System.out.printf("\n\n Nome : " + celular.getNome() + "\n Categoria : " + celular.getCategoria() + "\n CodigoBarras : " + celular.getCodigoBarras() + "\n PrecoBase : " + celular.getPrecoBase() + "\n PrecoFinal : " + celular.calcularPrecoFinal());

    }

}