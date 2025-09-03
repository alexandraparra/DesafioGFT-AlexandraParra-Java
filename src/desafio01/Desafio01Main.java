package desafio01;

public class Desafio01Main {
    public static void main(String[] args) {
        Produto caderno = new Produto("Caderno", 15.00);
        System.out.println("=========== Caderno Inicial ============");
        System.out.println(caderno);
        caderno.alterarPreco(20.00);

        System.out.println("\n=========== Caderno Alterado ============");
        String resultado = caderno.toString();
        System.out.println(resultado);
    }
}