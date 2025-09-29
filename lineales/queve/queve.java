import java.util.Queue;
import java.util.LinkedList;

public class queve {
    public static void main(String[] args) {
        Queue<Integer> cola = new LinkedList<>();

        cola.offer(10);
        cola.offer(20);
        cola.offer(30);

        System.out.println("Contenido de la cola: " + cola);

        System.out.println("Frente de la cola (peek): " + cola.peek());

        int eliminado = cola.poll();
        System.out.println("Elemento eliminado: " + eliminado);

        System.out.println("Cola después de eliminar: " + cola);
    }
}