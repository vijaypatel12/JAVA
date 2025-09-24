import java.util.regex.*;
public class regular{
    public static void main(String[]v){
        int count=0;
        Pattern p = Pattern.compile("ab");
        Matcher m = p.matcher("ababbaba");
        while(m.find()){
            count++;
            System.out.println(m.start());
        }
        System.out.println("repeated value"+count);
    }
}
