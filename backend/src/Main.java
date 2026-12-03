import java.time.YearMonth;
public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Blush cintilante", 35.0, "Oceane", "Rosto", "Rose Pink", YearMonth.of(2025, 5));
        Produto produto2 = new Produto("Iluminador Cookie", 289.0, "Benefit", "Rosto", "Champagne", YearMonth.of(2025, 12));
        System.out.println("Total de produtos criados: " + Produto.getTotalProdutos());
    }
    
}
