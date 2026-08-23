package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio21 {
    static void main() {
        byte idade = 60;
        if (idade < 12){
            System.out.println("Você é uma criança");
        } else if (idade >= 12 && idade <= 17) {
            System.out.println("Você é um adolescente");
        } else if (idade >= 18 && idade <= 59) {
            System.out.println("Você é um adulto");
        } else if (idade >= 60) {
            System.out.println("Você é um idoso");
        }
    }
}
