public class App {
    public static void pintarTabla(int[][]array){
        int sumaFila = 0;
        int sumaTodasFilas = 0;
        int sumaColumna = 0;
        for (int i = 0; i < 4; i++){
            sumaFila = 0;
            for (int j = 0; j < 5; j++){
                System.out.printf("%5d", array[i][j]);
                sumaFila += array[i][j];
            }
            sumaTodasFilas += sumaFila;
            System.out.printf("%4s"+"%5d%n","|", sumaFila);
        }
        System.out.println("-----------------------------------");
        for (int i = 0; i < 5; i++){
            sumaColumna = 0;
            for (int j = 0; j < 4; j++){
                sumaColumna += array[j][i];
            }
            System.out.printf("%5d", sumaColumna);
        }
        System.out.printf("%4s"+"%5d","|", sumaTodasFilas);
    }
    public static void main(String[] args) throws Exception {
        int[][] array;

        array = new int[4][5];
        for (int i = 0; i < 4; i++){
            
            for (int j = 0; j < 5; j++){
                array[i][j] = (int)(Math.random() * (999 - 100 + 1) + 100);
            }
        }
        pintarTabla(array);
    }
}
