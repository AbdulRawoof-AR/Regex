import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Regex {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("C:\\Users\\AbdulRawoofAR\\Downloads\\test.txt");
        Scanner sc = new Scanner(file);
        boolean linepresent = sc.hasNext();
        while(linepresent){
            String word = sc.next();
            int i = word.lastIndexOf(":");
            String mobile = word.substring(i+1);

            Pattern p = Pattern.compile("[0-9]{10}");
            Matcher m = p.matcher(mobile);
            if(m.find()){
                System.out.println(m.group()+ " is a valid Mobile Number.");
            }else {
                System.out.println(mobile+ " it is not a valid Mobile Number");
            }
        }
    }
}
