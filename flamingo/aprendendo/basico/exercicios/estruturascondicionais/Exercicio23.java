package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio23 {
    static void main() {
        int Salario = 8000;
        String res;
        if (Salario <= 1500){
            res = "Salário baixo";
        }else if (Salario >= 1501 && Salario <= 3000){
            res = "Salário médio";
        }else if (Salario >= 3001 && Salario <= 7000){
            res = "Salário bom";
        }else {
            res = "Salário Alto";
        }
        System.out.println(res);
    }
}
