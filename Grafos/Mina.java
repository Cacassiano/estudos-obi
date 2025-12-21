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
        System.out.println(countNumPedras(0, 0, 0, mina, new boolean[tamSala][tamSala], new HashSet<>()));
        sc.close();
        
    }

    static int countNumPedras(int x, int y, int numPedras, int[][] mina, boolean[][] vistos, Set<String> pedras) throws Exception{
        // Verifica se chegou ao final da sala
        if (x == tamSala-1 && y == tamSala-1) {
            return numPedras;            
        }
        //  Marca a posicao como visto
        vistos[x][y] = true;

        // Cria uma lista de caminhos com pedras
        System.out.println(pedras);
        int currentNumPedras = Integer.MAX_VALUE;
        boolean travou = true;
        for(int i = 0; i< dirx.length; i++) {
            int novoX = Math.max(Math.min(x + dirx[i], tamSala-1), 0);
            int novoY = Math.max(Math.min(y + diry[i], tamSala -1), 0);            

            if (vistos[novoX][novoY]) {
                continue;
            }

            if (mina[novoX][novoY] != 0) {
                pedras.add(novoX +" "+ novoY);
                continue;
            }
            travou = false;
            int novoNumPedras = countNumPedras(novoX, novoY, numPedras, mina, vistos, pedras);
            if (currentNumPedras> novoNumPedras) {
                currentNumPedras = novoNumPedras;
            }
        }
        // Caso ele trave não vou conseguir voltar
        if (travou) {
            for (String p : pedras) {
                Thread.sleep(1000);
                int novoNumPedras = countNumPedras(Integer.parseInt(p.charAt(0)+""), Integer.parseInt(p.charAt(2)+""), numPedras+1, mina, vistos, pedras);
                if (currentNumPedras > novoNumPedras) {
                    currentNumPedras = novoNumPedras;
                }
            }
            pedras.clear();
        }
        
        return currentNumPedras;
    }
}
