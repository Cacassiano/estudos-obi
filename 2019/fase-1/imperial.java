import java.util.*;


class imperial {
    
    static int tam = 0;
    static int[] nums;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tamNums = sc.nextInt();
        nums = new int[tamNums];

        for(int i = 0; i< tamNums; i++) {
            nums[i] = sc.nextInt();
        }

        Set<Integer> seqNums = new HashSet<>();
        for(int i = 0; i< tamNums; i++) {
            int total = 0;
            int prev = 0;

            seqNums.add(nums[i]);
            for(int k = 0; k< tamNums; k++) {
                for(int j =0; j< tamNums; j++) {
                    int current = nums[j];
                    if (!seqNums.contains(current)) {
                        continue;
                    }
                    if (prev!=current) {
                        seqNums.add(current);
                        total++;
                        //System.out.println(k+"--->"+current);
                        prev = current;
                    }
                }
                if (total > tam) {
                    tam = total;
                }
                seqNums.clear();
                seqNums.add(nums[i]);
            }
        }

        System.out.println(tam);
    }
}