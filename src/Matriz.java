public class Matriz {

    public static void main(String[] args) {
        int[][] numeros = new int[3][3];

        numeros[0][0] = 26;
        numeros[0][1] = 5;
        numeros[0][2] = 1;
        numeros[1][0] = 22;
        numeros[1][1] = 7;
        numeros[1][2] = 0;
        numeros[2][0] = 2;
        numeros[2][1] = 66;
        numeros[2][2] = 8;

        for (int i = 0; i < numeros.length; i++) { //linhas
            for (int j = 0; j < numeros[i].length; j++) { //colunas
                System.out.print(numeros[i][j] + " ");
            }
            System.out.println();
        }
    }
}