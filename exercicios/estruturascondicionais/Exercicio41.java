package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio41 {
    static void main() {
        double nota = 10;
        double presenca = 90;
        String resultado;

        if (nota >= 7 && presenca >= 75) {
            resultado = "Aprovado";
        } else if (nota >= 5 && presenca >=0) {
            resultado = "Recuperação";
        } else {
            resultado = "Reprovado";
        }
        System.out.println(resultado);
    }
}
