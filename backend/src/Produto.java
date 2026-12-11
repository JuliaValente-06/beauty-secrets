public class Produto {
    private String nome;
    private double precoSugerido;
    private Marca marca;
    private Categoria categoria;
    private Subcategoria subcategoria;
    private String cor;
    private Acabamento acabamento;
    private Textura textura;
    private Cobertura cobertura;
    private static int totalProdutos = 0;

    public Produto(String nome, double precoSugerido, Marca marca, Categoria categoria, Subcategoria subcategoria,
            String cor, Acabamento acabamento, Textura textura, Cobertura cobertura) {
        setNome(nome);
        setPrecoSugerido(precoSugerido);
        setMarca(marca);
        setCategoria(categoria);
        setSubcategoria(subcategoria);
        setCor(cor);
        setAcabamento(acabamento);
        setTextura(textura);
        setCobertura(cobertura);
        totalProdutos++;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String novoNome) {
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

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca novaMarca) {
        if (novaMarca == null) {
            System.out.println("A marca do produto não pode ser vazia.");
        } else {
            this.marca = novaMarca;
        }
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

    public Acabamento getAcabamento() {
        return acabamento;
    }

    public void setAcabamento(Acabamento novoAcabamento) {
        if (novoAcabamento == null) {
            System.out.println("O acabamento do produto não pode ser vazio.");
        } else {
            this.acabamento = novoAcabamento;
        }
    }

    public Textura getTextura() {
        return textura;
    }

    public void setTextura(Textura novaTextura) {
        if (novaTextura == null) {
            System.out.println("A textura do produto não pode ser vazia.");
        } else {
            this.textura = novaTextura;
        }
    }

    public Cobertura getCobertura() {
        return cobertura;
    }

    public void setCobertura(Cobertura novaCobertura) {
        if (novaCobertura == null) {
            System.out.println("A cobertura do produto não pode ser vazia.");
        } else {
            this.cobertura = novaCobertura;
        }
    }

    public static int getTotalProdutos() {
        return totalProdutos;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "nome='" + nome + '\'' +
                ", precoSugerido=" + precoSugerido +
                ", marca='" + marca + '\'' +
                ", categoria=" + categoria +
                ", subcategoria=" + subcategoria +
                ", cor='" + cor + '\'' +
                ", acabamento=" + acabamento +
                ", textura=" + textura +
                ", cobertura=" + cobertura +
                '}';
    }
}