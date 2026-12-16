public class Influenciadora extends Usuario {
    private Marca marcaParceira;

    public Influenciadora(String nome, Genero genero, String email, TomDePele tomDePele, Subtom subtom,
            TipoPele tipoPele, Marca marcaParceira) {
        super(nome, genero, email, tomDePele, subtom, tipoPele);
        setMarcaParceira(marcaParceira);
    }

    public Marca getMarcaParceira() {
        return marcaParceira;
    }

    public void setMarcaParceira(Marca marcaParceira) {
        if (marcaParceira == null) {
            System.out.println("A marca parceira não pode ser vazia.");
        } else {
            this.marcaParceira = marcaParceira;
        }
    }

    @Override
    public String apresentar() {
        if(getGenero() == Genero.FEMININO){
            return super.apresentar() + "\nVerificada por " + getMarcaParceira().getNome();
        }else if (getGenero() == Genero.MASCULINO){
            return super.apresentar() + "\nVerificado por " + getMarcaParceira().getNome();
        }else{
            return super.apresentar() + "\nVerificade por " + getMarcaParceira().getNome();
        }
    }

    @Override
    public String toString() {
        return "Influenciadora{" +
                "nome='" + getNome() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", tomDePele=" + getTomDePele() +
                ", subtom=" + getSubtom() +
                ", tipoPele=" + getTipoPele() +
                ", marcaParceira='" + marcaParceira + '\'' +
                '}';

    }
}
