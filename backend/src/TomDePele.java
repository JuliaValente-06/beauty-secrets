public enum TomDePele {
    MST_01("#F6EDE4", "Muito claro"),
    MST_02("#F3E7DB", "Claro"),
    MST_03("#F7EAD0", "Claro, levemente mais quente"),
    MST_04("#EADABA", "Claro a médio"),
    MST_05("#D7BD96", "Médio"),
    MST_06("#A07E56", "Médio, bronzeado a oliva"),
    MST_07("#825C43", "Médio a escuro"),
    MST_08("#604134", "Escuro"),
    MST_09("#3A312A", "Mais escuro"),
    MST_10("#292420", "Retinto");

    private final String corHex;
    private final String descricao;

    TomDePele(String corHex, String descricao) {
        this.corHex = corHex;
        this.descricao = descricao;
    }

    public String getCorHex() {
        return corHex;
    }

    public String getDescricao() {
        return descricao;
    }
}