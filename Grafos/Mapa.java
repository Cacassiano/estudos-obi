import java.util.*;

public class Mapa {

    static int[] dirx = {1, 0, -1, 0};
    static int[] diry = {0, 1, 0, -1};
    static List<Integer[]> vistos;
    static int xfim;
    static int yfim;
    static int colunas;
    static int linhas;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        linhas = sc.nextInt();
        colunas = sc.nextInt();
        int xini = 0;
        int yini = 0;
        vistos = new ArrayList<>();

        char[][] mapa = new char[linhas][colunas];

        for(int i =0; i< linhas; i++){
            String line = sc.next();
            for(int j = 0; j<colunas; j++) {
                mapa[i][j] =line.charAt(j);
                if (mapa[i][j] == 'o') {
                    xini = i;
                    yini = j;
                }
            }
        }
        
        findHermione(xini, yini, mapa);
        System.out.println(xfim+" "+yfim);
    }

    static void findHermione(int x, int y, char[][] mapa) {
        vistos.add(new Integer[]{x, y});
    
        for(int i =0; i<dirx.length; i++) {
            int newx = Math.min( Math.max( x+dirx[i], 0 ), linhas-1 );
            int newy = Math.min( Math.max( y+diry[i], 0 ), colunas-1 );
            boolean visto = false;

            for(Integer[] pos: vistos) {
                if (pos[0] == newx && pos[1] == newy) {
                    visto = true;
                    break;
                }
            }
            if (visto) {
                continue;
            }
            if (mapa[newx][newy] == 'H') {
                findHermione(newx, newy, mapa);
                return;
            }
        }

        xfim = x+1;
        yfim = y+1;
    }
}
