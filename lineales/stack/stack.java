import java.util.Stack;

public class stack {
    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();

        pila.push(10);
        pila.push(20);
        pila.push(30);

        System.out.println("Contenido del stack: " + pila);

        System.out.println("Elemento en la cima: " + pila.peek());

        int eliminado = pila.pop();
        System.out.println("Elemento eliminado: " + eliminado);

        System.out.println("Stack después del pop: " + pila);
    }
}