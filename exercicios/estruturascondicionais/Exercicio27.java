package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio27 {
    static void main() {
        byte CodigodoProduto= 5;
        String res;

        if (CodigodoProduto == 1){
            res = "Eletrônico";
        } else if (CodigodoProduto == 2) {
            res = "Alimento";
        } else if (CodigodoProduto == 3) {
            res = "Roupa";
        } else if (CodigodoProduto == 4) {
            res = "Livro";
        } else {
            res = "Código inválido";
        }
        System.out.println(res);
    }
}

