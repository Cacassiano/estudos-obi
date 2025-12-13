import java.util.*;

public class TocaDoSaci {

    static int linhas;
    static int colunas;
    static List<Integer[]> vistos;
    static final int[] dirx = {1, 0, 0, -1};
    static final int[] diry = {0,1,-1,0};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        linhas = sc.nextInt();
        colunas = sc.nextInt();
        vistos = new ArrayList<>();
        int numSalas = 0;

        int[] posIni = new int[2];
        int[][] mapa = new int[linhas][colunas];

        for(int i = 0; i< linhas; i++) {
            for(int j = 0;j< colunas; j++){
                mapa[i][j] = sc.nextInt();
                if (mapa[i][j] == 2) {
                    posIni[0] = i;
                    posIni[1] = j;
                }
            }
        }

        numSalas = findSaida(posIni[0], posIni[1], mapa, numSalas);
        System.out.println(numSalas);
        sc.close();
    }  

    static int findSaida(int x, int y, int[][] mapa, int contagem) {
        // System.out.println("Current element: "+ mapa[x][y]);
        vistos.add(new Integer[]{x, y});
        int contagemAtual = contagem+1;
        if (mapa[x][y] == 3) {
            return contagemAtual;
        }
        int melhorPath = Integer.MAX_VALUE;

        for(int i = 0; i<dirx.length; i++) {
            int newx = dirx[i]+x;
            int newy = diry[i]+y;
            boolean visto = false;
            // System.out.println("Current: "+ mapa[x][y]);
            // System.out.println(newx + " "+ newy);
            if ((newx >= linhas || newx<0) || (newy >= colunas || newy <0)) {
                continue;
            }

            for (Integer[] e : vistos) {
                if (e[0] ==newx && e[1] == newy) {
                    visto = true;
                    break;
                }
            }

            if (visto) {
                continue;
            }

            if (mapa[newx][newy] != 0) {
                int pathAtual = findSaida(newx, newy, mapa, contagemAtual);
                if (pathAtual < melhorPath) {
                    melhorPath = pathAtual;
                }
            }
        }

        return melhorPath;
    }  
}
