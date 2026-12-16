
public class Main {
    public static void main(String[] args) {


        Marca oceane = new Marca("Oceane", Pais.BRASIL);
        Marca benefit = new Marca("Benefit", Pais.ESTADOS_UNIDOS);

        Produto produto1 = new Produto("Blush cintilante", 35.0, oceane, Categoria.ROSTO, Subcategoria.BLUSH,
                "Rose Pink", Acabamento.CINTILANTE, Textura.CREMOSO, Cobertura.MEDIA);
        Produto produto2 = new Produto("Iluminador Cookie", 289.0, benefit, Categoria.ROSTO, Subcategoria.ILUMINADOR,
                "Champagne", Acabamento.CINTILANTE, Textura.EM_PO, Cobertura.ALTA);
        Produto produto3 = new Produto("null", 0, null, null, null, null, null, null, null);


        Usuario usuario1 = new Usuario("Julia Valente", Genero.FEMININO, "juvalente@gmail.com", TomDePele.MST_03, Subtom.FRIO, TipoPele.NORMAL);
        Usuario usuario2 = new Usuario("bruna macedo", Genero.FEMININO, null , TomDePele.MST_01, Subtom.FRIO, TipoPele.MISTA);
        Usuario usuario3 = new Usuario("Catarina carvalho", Genero.FEMININO, "catcarvalho", TomDePele.MST_02, Subtom.FRIO, TipoPele.NORMAL);

        Influenciadora influenciadora1 = new Influenciadora("Larissa gomes", Genero.OUTRO, "Larigomes07@gmail.com", TomDePele.MST_01, Subtom.FRIO, TipoPele.NORMAL, oceane);

        Resenha resenha1 = new Resenha(influenciadora1, produto1, 5, "Amei esse blush!");
        Resenha resenha2 = new Resenha(influenciadora1, produto2, 4, "Iluminador maravilhoso!");
        Resenha resenha3 = new Resenha(influenciadora1, produto3, 7, "Produto ok, nada demais.");

        System.out.println(produto1);
        System.out.println(produto2);
        System.out.println(produto3);
        System.out.println("Total de produtos criados: " + Produto.getTotalProdutos());

        System.out.println();


        System.out.println(usuario1);
        System.out.println(usuario2);
        System.out.println(usuario3);

        System.out.println("Total de usuários criados: " + Usuario.getTotalUsuarios());

        System.out.println();

        System.out.println(influenciadora1);
        System.out.println(influenciadora1.getNome());

        System.out.println();
        System.out.println(usuario1.apresentar());
        System.out.println();
        System.out.println(influenciadora1.apresentar());

        System.out.println();
        System.out.println(resenha1);   
        System.out.println(resenha2);
        System.out.println(resenha3);   

    }

}
