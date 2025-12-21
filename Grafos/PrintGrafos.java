import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class PrintGrafos{

    static HashMap<Integer, ArrayList<Integer>> tree;
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        int relacoes = sc.nextInt();
        tree = new HashMap<>();

        for(int i = 0; i<= relacoes; i++) {
            tree.put(i+1, new ArrayList<>());
        }

        for(int i = 1; i< relacoes;i++) {
            int value = sc.nextInt();
            int father = sc.nextInt();

            tree.get(father).add(value);
        }
        System.out.println(maiorDFS(1, 1));
        
    }

    private static int maiorDFS(int node, int previousHeight) {
        ArrayList<Integer> children = tree.get(node);
        if (children.isEmpty()) {
            return previousHeight;
        }
        int currentHeight = previousHeight +1;
        int greatestHeight = currentHeight;

        for(Integer i : children) {
            int childHeight = maiorDFS(i, currentHeight +1);
            if (greatestHeight < childHeight) {
                greatestHeight = childHeight;
            }
        }
        return greatestHeight;
    }
}