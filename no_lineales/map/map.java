import java.util.*;

public class map {
    public static void main(String[] args){
        Map<String, String> mapa = new HashMap<>();

        mapa.put("GT", "Guatemala");
        mapa.put("MX", "México");
        mapa.put("US", "Estados Unidos");

        System.out.println("GT -> " + mapa.get("GT"));

        System.out.println("\nContenido del mapa:");


        for (String clave : mapa.keySet()) {
            System.out.println(clave + " -> " + mapa.get(clave));
        }
    }
}