// Floyd para todos los pares

import java.util.Arrays;

public class FloydWarshall {

    static int[][] floydWarshall(int[][] dist) {
        int n = dist.length;
        int[][] d = new int[n][n];
        for (int i=0;i<n;i++) d[i]=Arrays.copyOf(dist[i], n);
        for (int k=0;k<n;k++)
            for (int i=0;i<n;i++)
                for (int j=0;j<n;j++)
                    if (d[i][k] + d[k][j] < d[i][j])
                        d[i][j] = d[i][k] + d[k][j];
        return d;
    }

    public static void main(String[] args) {
        int INF = 999999;
        int[][] dist = {
            {0, 10, INF, INF, 3},       
            {INF, 0, 2, INF, 4},        
            {INF, INF, 0, 9, INF},      
            {INF, INF, 7, 0, INF},      
            {INF, 1, 8, 2, 0}          
        };
        int[][] res = floydWarshall(dist);
        System.out.println("Matriz de distancias mínimas:");
        for (int[] row : res) System.out.println(Arrays.toString(row));
    }
}
