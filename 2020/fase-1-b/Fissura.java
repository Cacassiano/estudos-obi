import java.util.*;

class Fissura {
    static int tamMat;
    static boolean[][] visto;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        tamMat = sc.nextInt();
        char[][] mat = new char[tamMat][tamMat];
        visto = new boolean[tamMat][tamMat];
        
        int forca = sc.nextInt();
        for(int i = 0; i< tamMat; i++){
            String linha = sc.next();
            for(int j = 0; j<tamMat; j++){
                mat[i][j] = linha.charAt(j);
            }
        }
        sc.close();
        if(Integer.parseInt(mat[0][0]+"") > forca){
            printMat(mat);
            
            return;
        }
        Queue<Integer[]> queue = new LinkedList<>();
        queue.add(new Integer[]{0,0});
        while(!queue.isEmpty()){
            Integer[] pos = queue.poll();
            char current = mat[pos[0]][pos[1]];
            visto[pos[0]][pos[1]] = true;
            if(current == '*') continue;
            if(temAdj(mat, pos[0], pos[1], queue, forca)) {
                mat[pos[0]][pos[1]] = '*';
            }
        }
        printMat(mat);
    }
    
    
    static void printMat(char[][] mat){
        for(char[] linha: mat){
            for(char cell: linha){
                System.out.print(cell);
            }
            System.out.println();
        }
    }
    
    static boolean temAdj(char[][] mat, int x, int y, Queue<Integer[]> queue, int forca){
        final int[] dirx = {0, 1, 0, -1};
        final int[] diry= { 1, 0,-1, 0};
        boolean tem = false;
        if(x ==0 && y==0) tem = true;
        
        for(int i = 0; i< 4; i++){
            int adjx = dirx[i]+x;
            int adjy = diry[i]+y;
            if((adjy>=tamMat || adjy<0) || (adjx >= tamMat || adjx < 0)) {
                continue;
            }
            if(mat[adjx][adjy] == '*') {
                tem = true;
                continue;
            }
            if(Integer.parseInt(mat[adjx][adjy]+"") <= forca && !visto[adjx][adjy]) {
                queue.add(new Integer[]{adjx, adjy});
            }
        }
        
        return tem;
    }
}