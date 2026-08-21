package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio25 {
    static void main() {
       int xp = 11000;
       String res;
       if (xp < 1000){
           res = "Iniciante";
       }else if (xp >= 1000 && xp <= 4999){
           res = "Intemediário";
       } else if (xp >= 5000 && xp <= 9999) {
           res = "Avançado";
       } else {
           res = "Lendário";
       }
        System.out.println(res);
    }
}
