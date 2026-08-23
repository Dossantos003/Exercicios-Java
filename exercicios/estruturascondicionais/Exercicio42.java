package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio42 {
    static void main() {
        double saldo = 1500;
        double valorProduto = 2000;
        boolean clienteVip = true;

        String resultado;

        if(saldo >= valorProduto){
            resultado = "Compra aprovada";
        } else if (saldo <= valorProduto && clienteVip == true) {
            resultado = "Compra aprovada pelo VIP";
        }else {
            resultado = "Compra recusada";
        }
        System.out.println(resultado);
    }
}
