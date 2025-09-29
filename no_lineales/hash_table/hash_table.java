import java.util.Hashtable;

public class hash_table {
    public static void main(String[] args){
        Hashtable<Integer, String> tabla = new Hashtable<>();

        tabla.put(1, "Hola");
        tabla.put(2, "Mundo");

        System.out.println(tabla.get(1));
        System.out.println(tabla.get(2));
    }
}