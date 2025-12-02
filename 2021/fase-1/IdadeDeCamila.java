import java.util.Scanner;
import java.util.Arrays;
public class IdadeDeCamila {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] idades = new int[3];
        for(int i = 0; i<3; i++) {
            idades[i] = sc.nextInt();
        }

        Arrays.sort(idades);

        System.out.println(idades[1]);
    }
}
