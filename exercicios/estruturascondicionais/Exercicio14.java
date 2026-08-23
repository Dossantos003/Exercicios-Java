package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio14 {
    static void main() {
        boolean email = true;
        boolean senha = true;
        if (email && senha == true){
            System.out.println("Esta logado");
        }else {
            System.out.println("Senha ou email incorreto");
        }
    }
}

