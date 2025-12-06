import java.util.*;

public class Concurso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numNotas = sc.nextInt();
        int minAprove = sc.nextInt();
        int[] notas = new int[numNotas];

        for(int i =0; i< numNotas; i++) {
            notas[i] = sc.nextInt();
        }

        Arrays.sort(notas);

        System.out.println(notas[numNotas-minAprove]);
    }
}
