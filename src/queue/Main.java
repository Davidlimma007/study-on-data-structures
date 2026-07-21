package queue;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        /*
         * Segue o princípio de First In First Out (FIFO)
         * Pode ser implementada com arrays ou linked list
         */

        Queue<Integer> fila = new LinkedList<>();

        /*
         * Para adicionar podemos usar o offer ou add
         * offer -> caso não consiga adicionar, retorna false, é usado na maioria dos casos <-
         * add -> caso não consiga adicionar, lança exception
         */
        fila.offer(1);
        fila.add(2);
        fila.offer(3);
        fila.offer(55);
        fila.offer(3);
        fila.offer(33);

        System.out.println(fila);

        /*
         * Para remover podemos usar o poll ou remove
         * poll -> caso esteja vazia, retona null, é usado na maioria dos casos <-
         * remove -> caso esteja vazia, retorna NoSuchElementException
         */
        fila.poll();
        fila.remove();

        // retorna o primeiro elemento da fila, sem remover, caso esteja vazia, retorna null
        System.out.println(fila.peek());
        // retorna o primeiro elemento da fila, sem remover, caso esteja vazia, lança NoSuchElementException
        System.out.println(fila.element());

        System.out.println(fila.size()); // Verifica tamanho
        System.out.println(fila.isEmpty()); //verifica se está vazia, retorna valor Booleano
        System.out.println(fila.contains(33)); // Verifica se existe esse valor

        fila.clear(); // Limpa a fila
    }
}
