import java.time.YearMonth;

public class Produto {
    private String nome;
    private double preco;
    private String marca;
    private String categoria;
    private String cor;
    private YearMonth validade;
    private static int totalProdutos = 0;

    public Produto(String nome, double preco, String marca, String categoria, String cor, YearMonth validade) {
        this.nome = nome;
        this.preco = preco;
        this.marca = marca;
        this.categoria = categoria;
        this.cor = cor;
        this.validade = validade;
        totalProdutos++;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String novoNome){
        if (novoNome.isEmpty()) {
            System.out.println("O nome do produto não pode ser vazio.");
        } else {
            this.nome = novoNome;
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double novoPreco) {
        if (novoPreco > 0) {
            this.preco = novoPreco;
        }
    }

    public String getMarca() {
        return marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String novaCategoria) {
        if (novaCategoria == null || novaCategoria.isBlank()) {
            System.out.println("A categoria do produto não pode ser vazia.");
        } else {
            this.categoria = novaCategoria;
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

    public YearMonth getValidade() {
        return validade;
    }

    public void setValidade(YearMonth novaValidade) {
        if (novaValidade == null || novaValidade.isBefore(YearMonth.now())) {
            System.out.println("A validade do produto não pode ser no passado.");
        } else {
            this.validade = novaValidade;
        }
    }

    public static int getTotalProdutos() {
        return totalProdutos;
    }

}
