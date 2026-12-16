public class Resenha {
    private Influenciadora autora;
    private Produto produto;
    private int nota;
    private String texto;

    public Resenha(Influenciadora autora, Produto produto, int nota, String texto) {
        setAutora(autora);
        setProduto(produto);
        setNota(nota);
        setTexto(texto);
    }

    public Influenciadora getAutora() {
        return autora;
    }

    public void setAutora(Influenciadora autora) {
        if (autora == null) {
            System.out.println("A autora da resenha não pode ser vazia.");
        } else {
            this.autora = autora;
        }
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        if (produto == null) {
            System.out.println("O produto da resenha não pode ser vazio.");
        } else {
            this.produto = produto;
        }
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        if (nota < 1 || nota > 5) {
            System.out.println("A nota da resenha deve estar entre 1 e 5.");
        } else {
            this.nota = nota;
        }
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        if (texto == null || texto.isBlank()) {
            System.out.println("O texto da resenha não pode ser vazio.");
        } else {
            this.texto = texto;
        }
    }

    @Override
    public String toString() {
        return "Resenha{" +
                "autora=" + autora.getNome() +
                ", produto=" + produto.getNome() +
                ", nota=" + nota +
                ", texto='" + texto + '\'' +
                '}';
    }

}
