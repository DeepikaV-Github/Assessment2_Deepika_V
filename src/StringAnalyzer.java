import java.util.Scanner;


public class StringAnalyzer {

    public static void analyze(){
        Scanner scanner = new Scanner(System.in);
        StringBuilder st=new StringBuilder(scanner.nextLine());
        System.out.println("Original : "+st);
        System.out.println("Reversed :" + st.reverse().toString());

        StringBuilder sb=new StringBuilder("HDFC");
        StringBuilder sb1=new StringBuilder("hdfc");
        System.out.println("HDFC equals hdfc ->"+sb.equals(sb1));
        System.out.println("HDFC comparedto hdfc ->"+sb.compareTo(sb));
    }


}
