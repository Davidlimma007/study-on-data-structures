package hashmap;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        /*
         * Armazena os dados em pares Chave-Valor
         * A chave passa por uma função chamada Hash Function
         * Transforma a chave em um numero de índice
         * Usa o índice para armazenar o valor na memória (BUCKET)
         * LOAD FACTOR -> medida que define o quão cheio um hashmap pode ficar, antes de precisar aumentar o tamanho
         * Geralmente 70% a 75% (capacidade inicial * load factor = limite -> 19 * 0,75 = 12 (limite))
         * COLLISIONS -> quando duas chaves passam pelo hash e retornam o mesmo índice
         * Cada posição vira uma linkedlist, para se ocorrer esse choque, armazena outros valores na mesma posição.
         */

        Map<Integer, String> mapa = new HashMap<>();

        //Adiciona elementos
        mapa.put(1, "Martinez");
        mapa.put(2, "DiMaria");
        mapa.put(3, "Messi");

        System.out.println(mapa.get(2)); // Busca pela chave

        //Remove
        mapa.remove(1);

        System.out.println(mapa); // Lista geral
        System.out.println(mapa.containsKey(2)); // Verifica se existe uma chave, retorna valor Booleano
        System.out.println(mapa.containsValue("DiMaria")); // Verifica se existe um valor, retorna valor Booleano

        System.out.println(mapa.size()); // Verifica tamanho
        System.out.println(mapa.isEmpty()); //verifica se está vazia, retorna valor Booleano

        mapa.clear(); // Limpa o mapa
    }
}
