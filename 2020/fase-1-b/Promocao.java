import java.util.*;

class Promocao {
    static Set<Integer> cidadesVistas = new HashSet<>();
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numCidades = sc.nextInt();
        Map<String, Integer> onibusPorConexao = new HashMap<>();
        Map<Integer, List<Integer>> conexaos = new HashMap<>();
        for(int i =0; i<numCidades; i++) conexaos.put(i+1, new ArrayList<>());
        for(int i =0; i<numCidades-1;i++){
            int c1 = sc.nextInt();
            int c2 = sc.nextInt();
            int onibus = sc.nextInt();
            conexaos.get(c1).add(c2);
            conexaos.get(c2).add(c1);
            onibusPorConexao.put(c1+"-"+c2, onibus);
            onibusPorConexao.put(c2+"-"+c1, onibus);
        }
        sc.close();
        int best = 0;
        for(int i = 0; i<numCidades; i++) {
            cidadesVistas.clear();
            int caminho = dfsMaiorCaminho(onibusPorConexao, conexaos, 1, i+1, null);
            if(best< caminho) best = caminho;
        }
        System.out.println(best);
    }
    
    static int dfsMaiorCaminho(Map<String, Integer> onibusPorConexao, Map<Integer, List<Integer>> conexaos, int numRodovias, int currentCidade, Integer previousOnibus){
        
        cidadesVistas.add(currentCidade);
        List<Integer> conectadas = conexaos.get(currentCidade);
        
        if(conectadas.isEmpty()) return numRodovias;
        int best = numRodovias;
        
        for(int cidade: conectadas){
            if(cidadesVistas.contains(cidade)) continue;
            Integer onibus = onibusPorConexao.get(cidade+"-"+currentCidade);
            if(previousOnibus == onibus) continue;
            // System.out.println("Fazendo uma busca no caminho");
            int caminho = dfsMaiorCaminho(onibusPorConexao, conexaos, numRodovias+1, cidade, onibus);
            // System.out.println("Caminho="+ caminho );
            if(best<caminho) best = caminho;
        }
        
        return best;
    } 
}