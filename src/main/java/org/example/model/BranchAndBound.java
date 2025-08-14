package org.example.model;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BranchAndBound {
    private static int[][] ajedrez;
    private static int nodosExplorados = 0;
    private static int N;
    private static int maximo = 0;

    // Desde un punto existen 8 movimientos posibles
    private static final int[] movX = {-1, -1, 1, 1, -2, -2, 2, 2};
    private static final int[] movY = {-2, 2, -2, 2, -1, 1, -1, 1};


    public static boolean resolverRecorridoCaballoBB(int n, int x, int y) {
        ajedrez = new int[n][n];
        nodosExplorados = 0;
        N = n;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ajedrez[i][j] = -1;
            }
        }

        ajedrez[x][y] = 1;
        int nodosRecorridos = 1; //posición inicial
        long inicioTiempo = System.nanoTime();
        boolean solucion = backtrackBB(x, y, nodosRecorridos);
        long finTiempo = System.nanoTime();

        if (solucion) {
            System.out.println("Existe solución - tablero " + N + "x" + N);
        } else {
            System.out.println("No existe solución - tablero " + N + "x" + N);
        }
        imprimirTablero();
        System.out.println("Máximo de nodos recorridos: " + maximo + " de " + N*N + " nodos");
        System.out.println("Nodos explorados (movimientos realizados): " + nodosExplorados);
        System.out.println("Tiempo de ejecución: " + (finTiempo - inicioTiempo) / 1e6 + " ms");
        return solucion;
    }

    private static boolean backtrackBB(int x, int y, int nodosRecorridos){
        nodosExplorados++;
        if (nodosRecorridos > maximo){
            maximo = nodosRecorridos;
        }

        if (nodosRecorridos == N * N) {
            return true;
        }
        List<int[]> movOrdenados = ordenarMovimientos(x, y);

        for (int i = 0; i < movOrdenados.size(); i++) {
            int nx = movOrdenados.get(i)[0];
            int ny = movOrdenados.get(i)[1];

            if (nx >= 0 && ny >= 0 && nx < N && ny < N && ajedrez[nx][ny] == -1)  {
                ajedrez[nx][ny] = nodosRecorridos + 1;  // Asigna el número de movimiento
                if (backtrackBB(nx, ny, nodosRecorridos + 1)) {
                    return true;
                }
                ajedrez[nx][ny] = -1; 
            }
        }

        return false;

    }

    private static List<int[]> ordenarMovimientos(int x, int y) {
        List<int[]> movimientos = new ArrayList<>();

        for (int i = 0; i < 8; i++) {
            int nx = x + movX[i];
            int ny = y + movY[i];

            if (nx >= 0 && ny >= 0 && nx < N && ny < N && ajedrez[nx][ny] == -1) {
                int movPosibles = contarMovimientosPosibles(nx, ny);
                movimientos.add(new int[]{nx, ny, movPosibles});
            }
        }
        // Ordenar ascendentemente por cantidad de movimientos posibles
        movimientos.sort(Comparator.comparingInt(mov -> mov[2]));

        List<int[]> resultadoOrdenado = new ArrayList<>();

        for (int i = 0; i < movimientos.size(); i++) {
            int[] mov = movimientos.get(i);
            resultadoOrdenado.add(new int[]{mov[0], mov[1]});
        }
        return resultadoOrdenado;
    }

    private static int contarMovimientosPosibles(int x, int y) {
        int contador = 0;
        for (int i = 0; i < 8; i++) {
            int nx = x + movX[i];
            int ny = y + movY[i];
            if (nx >= 0 && ny >= 0 && nx < N && ny < N && ajedrez[nx][ny] == -1) {
                contador++;
            }
        }
        return contador;
    }

    // Imprime el recorrido
    private static void imprimirTablero() {
        System.out.println("Recorrido del caballo:");
        for (int[] fila : ajedrez) {
            for (int celda : fila) {
                System.out.printf("%3d ", celda);
            }
            System.out.println();
        }
    }

}
