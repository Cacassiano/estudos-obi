import java.util.*;

public class JogoDaVida {

    static int numRounds;
    static int nLinhas;
    static Integer numVivas = 0;
    static int[][] original;
    static final int[] dirx = {1, -1, 0, 0, 1, -1, 1, -1};
    static final int[] diry = {0, 0, 1, -1, 1, -1, -1, 1};
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        nLinhas = sc.nextInt();
        numRounds = sc.nextInt();
        original = new int[nLinhas][nLinhas];
        
        for(int i = 0; i<nLinhas; i++) {
            String linha = sc.next();
            String[] nums = linha.split("");
            for(int j = 0; j<nLinhas; j++) {
                original[i][j] = Integer.parseInt(nums[j]);
            }
        }

        // Faz a simulacao
        for(int i = 0; i< numRounds; i++) {
            int[][] temp = new int[nLinhas][nLinhas];
            for(int tx = 0; tx< nLinhas; tx++) {
                for(int ty = 0; ty< nLinhas; ty++){
                    numVivas = 0;
                    int cellValue = original[tx][ty];
                    calcNumVizinhos(tx, ty);
                    
                    if (cellValue ==0 && numVivas == 3) {
                        temp[tx][ty] = 1;
                        continue;
                    }
                    
                    if (cellValue == 1 && (numVivas == 2 || numVivas == 3)) {
                        temp[tx][ty] = 1; 
                        continue;
                    }
                }
            }
            original = temp;
        }
        for (int[] i : original) {
            for(int j: i) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void calcNumVizinhos(int x, int y) {
        for(int i = 0 ; i< dirx.length; i++) {
            int tx = x + dirx[i];
            int ty = y + diry[i];
            
            try{
                int adjVal = original[tx][ty];
                if (adjVal == 1) {
                    numVivas++;
                }
            }catch(Exception e) {
                continue;
            }
        }
    }
}