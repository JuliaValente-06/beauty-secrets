
public class Main {
    public static void main(String[] args) {


        Marca oceane = new Marca("Oceane", Pais.BRASIL);
        Marca benefit = new Marca("Benefit", Pais.ESTADOS_UNIDOS);

        Produto produto1 = new Produto("Blush cintilante", 35.0, oceane, Categoria.ROSTO, Subcategoria.BLUSH,
                "Rose Pink", Acabamento.CINTILANTE, Textura.CREMOSO, Cobertura.MEDIA);
        Produto produto2 = new Produto("Iluminador Cookie", 289.0, benefit, Categoria.ROSTO, Subcategoria.ILUMINADOR,
                "Champagne", Acabamento.CINTILANTE, Textura.EM_PO, Cobertura.ALTA);
        Produto produto3 = new Produto("null", 0, null, null, null, null, null, null, null);

        System.out.println(produto1);
        System.out.println(produto2);
        System.out.println(produto3);

        System.out.println("Total de produtos criados: " + Produto.getTotalProdutos());
    }

}
