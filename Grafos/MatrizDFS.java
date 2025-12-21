import java.util.ArrayList;

public class MatrizDFS {

    static ArrayList<Integer[]> vistos;

    static final int[] dirx = {0, 1, -1, 0};
    static final int[] diry = {-1, 0, 0,1};
    static final int linhas = 3;
    static final int colunas = 3;
    public static void main(String[] args) {
        int[][] mapa = {
            {0, 1 , 2},
            {1, 1 , 1}, 
            {1, 1, 1}
        };
        vistos = new ArrayList<>();
        System.out.println(dfs(0 ,0, mapa, 0));
    }

    static int dfs(int x, int y, int[][] mapa, int casas) {
        
        int currentCasas = ++casas;
        int value = mapa[x][y];
        if (value == 2) {
            return casas;
        }
        
        vistos.add(new Integer[]{x,y});
        int max = Integer.MAX_VALUE;
        for(int i = 0; i< dirx.length; i++){
            int newx = x+dirx[i];
            int newy = y+diry[i];

            // System.out.println(newx + "----"+ newy);

            if ((newy < 0 || newy >= colunas) || (newx < 0 || newx >= linhas)) {
                continue;
            }
            boolean visto = false;
            for (Integer[] e : vistos) {
                if (e[0] == newx && e[1] == newy) {
                    visto = true;
                    break;
                }
            }
            
            if (visto) {
                continue;
            }

            int newCasas = dfs(newx, newy, mapa, currentCasas);
            // System.out.println(newCasas);
            if (max > newCasas && newCasas> -1) {
                max = newCasas;
            }
        }
        return max == Integer.MAX_VALUE ?  -1: max;
    }
    

}
