package flamingo.aprendendo.basico.exercicios.estruturascondicionais;

public class Exercicio24 {
    static void main() {
      int temperatura = 23;
      String res; 
      if (temperatura < 15){
          res = "Está muito frio";
      } else if (temperatura >= 15 && temperatura <= 25) {
          res = "Está agradavel";
      } else if  (temperatura >= 26 && temperatura <= 35){
          res = "Quente";
      } else {
          res = "Muito Quente";
      }
        System.out.println(res);
    }
}
