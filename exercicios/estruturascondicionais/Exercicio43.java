package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio43 {
    static void main() {
        byte idade = 20;
        boolean temCarteirinhaEstudante = false;
        String resultado;

        if(idade <=12 || temCarteirinhaEstudante == true){
            resultado = "Paga meia";
        }else {
            resultado = "Paga inteira";
        }
        System.out.println(resultado);
    }
}
