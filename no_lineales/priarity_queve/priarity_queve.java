import java.util.PriorityQueue;

public class priarity_queve {
    public static void main(String[] args){
        PriorityQueue<Integer> cola = new PriorityQueue<>();

        cola.add(30);
        cola.add(10);
        cola.add(20);

        System.out.println(cola.poll()); // 10
        System.out.println(cola.poll()); // 20
        System.out.println(cola.poll()); // 30
    }
}