public class matriz{
    public static void main(String[] args){
        int[][] matriz = {
            {50, 20, 30},
            {30, 20, 10},
            {10, 10, 10},
        };
        

        System.out.println("suma de filas");;


        for (int y = 0; y < matriz.length; y++) {
        int suma = 0;
        for (int x = 0; x < matriz[y].length; x++) {
            System.out.printf("%d ", matriz[y][x]);
            suma += matriz[y][x];
        }
        System.out.printf("= %d\n", suma);
        }
    }
}