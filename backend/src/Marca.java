public class Marca {
    private String nome;
    private Pais paisOrigem;

    public Marca(String nome,  Pais paisOrigem) {
        setNome(nome);
        setPaisOrigem(paisOrigem);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
       if(nome == null || nome.isBlank()) {
            System.out.println("O nome da marca não pode ser vazio.");
        } else {
            this.nome = nome;
        }
    }

    public Pais getPaisOrigem() {
        return paisOrigem;
    }

    public void setPaisOrigem(Pais paisOrigem) {
        if(paisOrigem == null){
            System.out.println("A marca deve ter um país de origem válido.");
        } else {
            this.paisOrigem = paisOrigem;
        }
    }

    @Override
    public String toString() {
        return "Marca{" +
                "nome='" + nome + '\'' +
                ", paisOrigem=" + paisOrigem +
                '}';
    }   



}


