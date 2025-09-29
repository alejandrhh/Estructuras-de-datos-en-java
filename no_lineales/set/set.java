import java.util.HashSet;
import java.util.Set;

public class set {
    public static void main(String[] args){
        Set<String> conjunto = new HashSet<>();

        conjunto.add("Manzana");
        conjunto.add("Banana");
        conjunto.add("Cereza");

        for (String fruta : conjunto){
            System.out.println(fruta);
        }
    }
}