package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio26 {
    static void main() {
        byte StatusPedido = 5;
        String res;

        if (StatusPedido == 1){
            res = "Pedido Recebido";
        } else if (StatusPedido == 2) {
            res = "Pedido em Preparação";
        } else if (StatusPedido == 3) {
            res = "Pedido enviado";
        } else if (StatusPedido == 4) {
            res = "Pedido entregue";
        } else {
            res = "Status inválido";
        }
        System.out.println(res);
    }
}
