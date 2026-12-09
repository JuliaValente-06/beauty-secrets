

public class Produto {
    private String nome;
    private double precoSugerido;
    private String marca;
    private Categoria categoria;
    private Subcategoria subcategoria;
    private String cor;
    private static int totalProdutos = 0;

   public Produto(String nome, double precoSugerido, String marca, Categoria categoria, Subcategoria subcategoria, String cor) {
    setNome(nome);
    setPrecoSugerido(precoSugerido);
    this.marca = marca;
    setCategoria(categoria);
    setSubcategoria(subcategoria);
    setCor(cor);
    totalProdutos++;
}

    public String getNome() {
        return nome;
    }

    public void setNome(String novoNome){
        if (novoNome == null || novoNome.isBlank()) {
            System.out.println("O nome do produto não pode ser vazio.");
        } else {
            this.nome = novoNome;
        }
    }

    public double getPrecoSugerido() {
        return precoSugerido;
    }

    public void setPrecoSugerido(double novoPreco) {
        if (novoPreco > 0) {
            this.precoSugerido = novoPreco;
        }
    }

    public String getMarca() {
        return marca;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria novaCategoria) {
        if (novaCategoria == null) {
            System.out.println("A categoria do produto não pode ser vazia.");
        } else {
            this.categoria = novaCategoria;
        }
    }

    public Subcategoria getSubcategoria() {
        return subcategoria;
    }   

    public void setSubcategoria(Subcategoria novaSubcategoria) {
        if (novaSubcategoria == null) {
            System.out.println("A subcategoria do produto não pode ser vazia.");
        } else {
            this.subcategoria = novaSubcategoria;
        }
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String novaCor) {
        if (novaCor == null || novaCor.isBlank()) {
            System.out.println("A cor do produto não pode ser vazia.");
        } else {
            this.cor = novaCor;
        }
    }

    public static int getTotalProdutos() {
        return totalProdutos;
    }


    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", precoSugerido=" + precoSugerido +
                ", marca='" + marca + '\'' +
                ", categoria=" + categoria +
                ", subcategoria=" + subcategoria +
                ", cor='" + cor + '\'' +
                '}';
    }

}
