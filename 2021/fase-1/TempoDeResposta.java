import java.util.*;

public class TempoDeResposta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Map<Integer, Integer> amigosPorTempo= new HashMap<>();

        for(int i = 0; i< n; i++) {
            String[] temp = sc.next().split(" ");
            String tipo = temp[0];
            int x = Integer.parseInt(temp[1]);

            boolean existeAmigo = amigosPorTempo.containsKey(x);

            if (tipo.equals("T")) {
                !amigosPorTempo.keySet().isEmpty()
            }

            if(tipo.equals("R")) {
                if (!existeAmigo) {
                    amigosPorTempo.put(x, 0);
                }


            }
        }
    }
}
