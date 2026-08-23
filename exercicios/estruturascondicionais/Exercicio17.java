package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio17 {
    static void main() {
       boolean TemCNH = false;
       byte idade = 18;
        if (idade >= 18 && TemCNH == true){
            System.out.println("Você pode dirigir");
        } else {
            System.out.println("Você não pode dirigir");
        }
    }
}
