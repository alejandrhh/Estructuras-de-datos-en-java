import java.util.Deque;
import java.util.ArrayDeque;

public class deque {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(10); // [10]
        deque.addLast(20);  // [10, 20]
        deque.addFirst(5);  // [5, 10, 20]

        System.out.println("Contenido del Deque: " + deque);

        System.out.println("Primer elemento: " + deque.peekFirst());
        System.out.println("Último elemento: " + deque.peekLast());

        deque.removeFirst();
        deque.removeLast();

        System.out.println("Después de eliminar extremos: " + deque);
    }
}