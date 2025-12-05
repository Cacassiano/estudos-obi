import java.util.*;

public class TempoDeResposta {

    private static String previous = "";
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Map<String, Integer> amigosPorTempo= new TreeMap<>();
        List<String> esperandoResposta = new ArrayList<>();

        for(int i = 0; i< n; i++) {
            String tipo = sc.next();
            String x = sc.next();

            if (tipo.equals("T") && !esperandoResposta.isEmpty()) {
                int time =  Integer.parseInt(x);
                incrementAll(esperandoResposta, amigosPorTempo, time);
            }

            if(tipo.equals("R")) {
                int value = amigosPorTempo.getOrDefault(x, 0);
                // if (!previous.equals("T") && value>0) {
                //     value++;
                // }
                amigosPorTempo.put(x, value);
                incrementAll(esperandoResposta, amigosPorTempo, 1);
                esperandoResposta.add(x);

            }

            if (tipo.equals("E")) {
                if (!previous.equals("T")) {
                    incrementAll(esperandoResposta, amigosPorTempo, 1);
                    esperandoResposta.remove(x);
                } else {
                    esperandoResposta.remove(x);
                    incrementAll(esperandoResposta, amigosPorTempo, 1);
                }
            }

            previous = tipo;
            
        }

        amigosPorTempo.forEach((k, v) -> {
            if (esperandoResposta.contains(k)) {
                v = -1;
            }
            System.out.println(k+" "+v);
        });
    }

    public static void incrementAll(List<String> espera, Map<String, Integer> map, int time) {
        if (previous.equals("T")) {
            return;
        }
        espera.forEach(e -> {
            int value = map.get(e);
            map.put(e, value+time);
        });
    }

}
