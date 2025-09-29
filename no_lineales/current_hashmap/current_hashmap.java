import java.util.concurrent.ConcurrentHashMap;

class currenthashmap {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> mapa = new ConcurrentHashMap<>();

        mapa.put("A", 1);
        mapa.put("B", 2);
        mapa.put("C", 3);

        System.out.println("Valor de A: " + mapa.get("A"));

        mapa.replace("B", 20);

        mapa.putIfAbsent("C", 30);
        mapa.putIfAbsent("D", 40);

        System.out.println("\nContenido del mapa:");
        mapa.forEach((clave, valor) -> 
            System.out.println(clave + " -> " + valor)
        );

        mapa.remove("A");

        System.out.println("\nDespués de eliminar A:");
        mapa.forEach((clave, valor) -> 
            System.out.println(clave + " -> " + valor)
        );
    }
}