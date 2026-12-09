
public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Blush cintilante", 35.0, "Oceane", Categoria.ROSTO, Subcategoria.BLUSH, "Rose Pink");
        Produto produto2 = new Produto("Iluminador Cookie", 289.0, "Benefit", Categoria.ROSTO, Subcategoria.ILUMINADOR, "Champagne");
        Produto produto3 = new Produto("null", 0, null, null, null, null);
        System.out.println(produto3);
        System.out.println("Total de produtos criados: " + Produto.getTotalProdutos());
    }
    
}
