import java.util.*;

public class Mobile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numPecas = sc.nextInt();

        int primeiraPeca = 0;
        Map<Integer, List<Integer>> filhos = new Hashtable<>();

        for(int i =0; i< numPecas; i++) {
            int peca = sc.nextInt();    
            int relacionamento = sc.nextInt();
            if (relacionamento == 0) {
                primeiraPeca = peca;
                continue;
            }

            List<Integer> filhosList = filhos.getOrDefault(relacionamento, new ArrayList<>());
            filhosList.add(peca);
            filhos.put(relacionamento, filhosList);
        }
        if (numPecas <= 3 ) {
            System.out.println("bem");
            return;
        }
        if (filhos.get(primeiraPeca) == null) {
            System.out.println("mal");
            return;
        }
        if (!estaBalanceado(primeiraPeca, filhos)) {
            System.out.println("mal");
            return;
        }
        System.out.println("bem");
    }


    private static boolean estaBalanceado(int node, Map<Integer, List<Integer>> grafo){
        List<Integer> currentChildren = grafo.getOrDefault(node, new ArrayList<>()); 
        if (currentChildren.isEmpty()) {
            return true;
        }

        int altura = -1;
        for (Integer child : currentChildren) {
            
            if (!estaBalanceado(child, grafo)) {
                return false;
            }
            int currentHeight = countNodes(child, grafo);
            //System.out.println(altura + "--"+ currentHeight);
            if (altura == -1) {
                altura = currentHeight;
                continue;
            }
            if (altura != currentHeight) {
                return false;
            }
        }
        return true;
    } 

    private static int countNodes(int node, Map<Integer, List<Integer>> grafo) {
        List<Integer> children = grafo.getOrDefault(node, new ArrayList<>());
        if (children.isEmpty()) {
            return 1;        
        }

        int count = 1;
        for (Integer child : children) {
            count += countNodes(child, grafo);
        }
        return count;
    }
}