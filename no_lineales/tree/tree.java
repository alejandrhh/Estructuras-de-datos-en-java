import java.util.TreeSet;

public class tree {
    public static void main(String[] args){
        TreeSet<Integer> arbol = new TreeSet<>();

        arbol.add(30);
        arbol.add(10);
        arbol.add(20);

        for (Integer num : arbol) {
            System.out.println(num);
        }
    }
}