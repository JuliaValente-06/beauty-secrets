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

    public String getCor() {
        return cor;
    }

    public YearMonth getValidade() {
        return validade;
    }

    public static int getTotalProdutos() {
        return totalProdutos;
    }

}
