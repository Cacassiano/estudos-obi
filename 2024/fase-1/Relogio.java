import java.util.*;

public class Relogio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long horas = sc.nextLong();
        long min = sc.nextLong();
        long secs = sc.nextLong();
        long atrasoEmSecs = sc.nextInt();
        long totalEmSecs = (secs+atrasoEmSecs) + 60 *(min + (60*horas));

        horas = totalEmSecs / 3600;
        totalEmSecs -= horas*3600;
        min = totalEmSecs / 60;
        totalEmSecs -= min*60;

        System.out.println(horas % 24);
        System.out.println(min);
        System.out.println(totalEmSecs);
    }
}