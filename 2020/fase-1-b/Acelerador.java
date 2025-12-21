import java.util.*;

class Acelerador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int disPercorrida = sc.nextInt();
        sc.close();
        Map<Integer, Integer> sensorDis = new HashMap<>();
        sensorDis.put(3, 1);
        sensorDis.put(4, 2);
        sensorDis.put(5, 3);
        
        disPercorrida -= 3;
        if(disPercorrida > 8) {
            disPercorrida -= 8*(disPercorrida/8);
        }
        System.out.println(sensorDis.get(disPercorrida));
    }
}