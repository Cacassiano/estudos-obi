import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class ZeroParaCancelar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        int n = sc.nextInt();
        Deque<Integer> nums = new LinkedList<>();

        for(int i = 0; i< n; i++) {
            int temp = sc.nextInt();
            if(temp == 0) {
                total -= nums.pollLast();
                continue;
            }
            total += temp;
            nums.addLast(temp);
        }

        System.out.println(total);
    }
}
