import java.util.*;

class Pandemia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numAmigos = sc.nextInt();
        int diasDeReuniao = sc.nextInt();
        Set<Integer> infectados = new HashSet<>();
        
        int primeiroInfectado = sc.nextInt();
        int diaQueEstavaInfectado = sc.nextInt()-1;
        List<Integer> presentesReuniao = new ArrayList<>();
        
        for(int i = 0; i<diasDeReuniao; i++){
            if(i == diaQueEstavaInfectado){
                infectados.add(primeiroInfectado);
            }
            int numPessoas = sc.nextInt();
            boolean tinhaInfectado = false;
            for(int j = 0; j<numPessoas; j++){
                
                int pessoa = sc.nextInt();
                presentesReuniao.add(pessoa);
                
                if(infectados.contains(pessoa)){
                    tinhaInfectado = true;
                }
            }
            if(infectados.size() == numAmigos){
                break;
            }
            if(tinhaInfectado){
                infectados.addAll(presentesReuniao);
            }
            presentesReuniao.clear();
        }
        
        System.out.println(infectados.size());
        sc.close();
    }
}
