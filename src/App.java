public class App {
    public static void encontrarMaior(int[] numeros){
        int maior = numeros[0];
        for(int i = 0; i < numeros.length; i++) {
          if (numeros[i] > maior) {
            maior = numeros[i];
          }
        }
        System.out.println("o numero maior é: " + maior);
    }


    public static void main(String[] args) throws Exception {
    int[] numeros = {10, 20, 30, 40, 50};
    encontrarMaior(numeros);
    }
}