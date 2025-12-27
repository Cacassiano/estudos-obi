import java.util.*;

public class Mina {

    static final int[] dirx = {0, 1, -1, 0};
    static final int[] diry = {1, 0, 0, -1};
    static int tamSala;
    static List<Integer[]> pedras = new ArrayList<>();
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        tamSala = sc.nextInt();

        int[][] mina = new int[tamSala][tamSala];

        for(int i = 0; i< tamSala; i++){
            for(int j = 0; j< tamSala; j++){
                mina[i][j] = sc.nextInt();
            }
        }
        System.out.println(countNumPedras(mina));
        sc.close();
        
    }

    static int countNumPedras(int[][] mina) throws Exception{
        
        Deque<Integer[]> queue = new LinkedList<>();
        boolean[][] vistos = new boolean[tamSala][tamSala];

        queue.addFirst(new Integer[]{0, 0});       
        int numPedras = 0;
        int numLevelPedras = 0;
        int numVazios = 1;
        while (!queue.isEmpty()) {
            Integer[] pos = queue.pop();
            int x = pos[0];
            int y = pos[1];
            if (x == tamSala-1 && y == tamSala-1) {
                break;
            }
            if (numVazios >0 && mina[x][y] == 1 && numLevelPedras == 0) {
                queue.addLast(new Integer[]{x, y});
                continue;
            } 

            if (numLevelPedras > 0 ) {
                numLevelPedras--;
            }

            if (mina[x][y] == 0) {
                numVazios--;
            }

            if (x == tamSala-1 && y == tamSala-1) {
                break;
            }
            for(int i = 0; i< dirx.length; i++) {
                int novoX = Math.max(Math.min(pos[0] + dirx[i], tamSala-1), 0);
                int novoY = Math.max(Math.min(pos[1] + diry[i], tamSala -1), 0);            

                if (vistos[novoX][novoY]) {
                    continue;
                }
                vistos[novoX][novoY] = true;
                if (mina[novoX][novoY] == 0) {
                    numVazios++;
                }
                queue.addLast(new Integer[]{novoX, novoY});
            }
            if (numVazios  == 0 && numLevelPedras ==0) {
                numLevelPedras = queue.size();
                numPedras++;
            }
        }
        return numPedras;
        
        
    }
}
