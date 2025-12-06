import java.util.Scanner;

public class Ogro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int esq = sc.nextInt();
        int dir = sc.nextInt();

        if (esq > dir) {
            System.out.println(esq+dir);
            return;
        }
        System.out.println((dir-esq)*2);
    }
}  
