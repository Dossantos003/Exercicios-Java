package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio33 {
    static void main() {
        double saldo = 1200;
        double produto = 1000;
        String resultado = (saldo >= produto) ? "Compra aprovada"  : "Saldo insuficiente";
        System.out.println(resultado);
    }
}
