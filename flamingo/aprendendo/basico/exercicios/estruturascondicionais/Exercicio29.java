package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio29 {
    static void main() {
        float IMC = 20.05f;
        String res;

        if (IMC < 18.50){
            res = "Abaixo do peso";
        } else if (IMC >= 18.50 && IMC <= 24.90 ) {
            res = "Peso normal";
        } else if (IMC >= 25 && IMC <= 29.99) {
            res = "Sobrepeso";
        } else {
            res = "Obesidade";
        }
        System.out.println(res);
    }
}
