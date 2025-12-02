import java.util.*;



public class CifraNlogônia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String normal = sc.next();
        StringBuilder sb = new StringBuilder();
        
        Map<Character, Integer> vogalsByPosition = new HashMap<>();
        vogalsByPosition.put('a', 0);
        vogalsByPosition.put('e', 4);
        vogalsByPosition.put('i', 8);
        vogalsByPosition.put('o', 14);
        vogalsByPosition.put('u', 20);
        
        
        
        Character[] vogals = {'a', 'e', 'i', 'o', 'u'};

        String alphabeto = "a b c d e f g h i j k l m n o p q r s t u v x z".replace(" ", "");
        for(int i = 0; i< normal.length(); i++) {
            char current = normal.charAt(i);
            sb.append(current);
            if (!vogalsByPosition.containsKey(current)) {
                int cosIndex = alphabeto.indexOf(current);
                int distance = Integer.MAX_VALUE;
                char vogal = 'a';
                int temp = 0;
                for(char key: vogals) {
                    temp = Math.abs(cosIndex-vogalsByPosition.get(key));
                    if(temp<distance) {
                        distance = temp;
                        vogal = key;
                        continue;
                    }
                    break;
                }
                sb.append(vogal);
                int nextCosPos = cosIndex;
                char nextCos = 'a';

                do  {
                    nextCosPos +=1;
                    if (nextCosPos==alphabeto.length()) {
                        nextCosPos = alphabeto.length()-1;
                    }
                    nextCos = alphabeto.charAt(nextCosPos);
                }while(vogalsByPosition.containsKey(nextCos));

                sb.append(nextCos);
            }
        }
        System.out.println(sb.toString());
    }    
}