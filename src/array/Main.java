package array;

public class Main {
    public static void main(String[] args) {

        /*
        * Tamanho fixo
        * Dados Homogênios
        * Cada elemento tem seu indice
        * Armazenados em posições consecutivas na memória
        * Não remove elementos, apenas sobrescreve
         */

        int[] array = new int[3];

        //Adicionar Valores
        array[0] = 1;
        array[1] = 2;
        array[2] = 3;

        for (int i = 0 ; i < array.length ; i++){
            System.out.println(array[i]);
        }
    }
}
