public class Usuario {
    private String nome;
    private Genero genero;
    private String email;
    private TomDePele tomDePele;
    private Subtom subtom;
    private TipoPele tipoPele;
    private static int totalUsuarios = 0;   

    public Usuario(String nome, Genero genero, String email, TomDePele tomDePele, Subtom subtom, TipoPele tipoPele) {
        setNome(nome);
        setGenero(genero);
        setEmail(email);
        setTomDePele(tomDePele);
        setSubtom(subtom);
        setTipoPele(tipoPele);
        totalUsuarios++;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String novoNome) {
        if (novoNome == null || novoNome.isBlank()) {
            System.out.println("O nome do usuário não pode ser vazio.");
        } else {
            this.nome = novoNome;
        }
    }

    public Genero getGenero() {
        return genero;
    }   


    public void setGenero(Genero genero) {
        if (genero == null) {
            System.out.println("O gênero do usuário não pode ser vazio.");
        } else {
            this.genero = genero;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            System.out.println("Por favor, insira um email válido.");
        } else {

            this.email = email;
        }
    }

    public TomDePele getTomDePele() {
        return tomDePele;
    }

    public void setTomDePele(TomDePele tomDePele) {
        if (tomDePele == null) {
            System.out.println("O tom de pele do usuário não pode ser vazio.");
        } else {
            this.tomDePele = tomDePele;
        }
    }

    public Subtom getSubtom() {
        return subtom;
    }

    public void setSubtom(Subtom subtom) {
        if (subtom == null) {
            System.out.println("O subtom não pode ser vazio.");
        } else {
            this.subtom = subtom;
        }
    }

    public TipoPele getTipoPele() {
        return tipoPele;
    }

    public void setTipoPele(TipoPele tipoPele) {
        if (tipoPele == null) {
            System.out.println("O tipo de pele não pode ser vazio.");

        } else {
            this.tipoPele = tipoPele;
        }

    }


    public static int getTotalUsuarios() {
        return totalUsuarios;
    }



    public String apresentar(){
        return "Informações de " + getNome() + "\n" + 
               "Tom de pele: " + getTomDePele().getDescricao() + "\n" +
                "Subtom: " + getSubtom() + "\n" +
                "Tipo de pele: " + getTipoPele() + "\n"
            ;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", tomDePele=" + tomDePele +
                ", subtom=" + subtom +
                ", tipoPele=" + tipoPele +
                '}';
    }

}
