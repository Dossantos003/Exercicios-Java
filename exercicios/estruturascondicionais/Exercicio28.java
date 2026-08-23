package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio28 {
    static void main() {
        int Plano = 2;
        String res;

        if (Plano == 1){
            res = "Plano Básico";
        } else if (Plano == 2) {
            res = "Plano Intermediário";
        } else if (Plano == 3) {
            res = "Plano Prémium";
        } else {
            res = "Plano inválido";
        }
        System.out.println(res);
    }
}
