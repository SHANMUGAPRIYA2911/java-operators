import java.util.Scanner;
public class Q20{        
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        int marks = sc.nextInt();
        String result = (marks >= 40) ? "Pass" : "Fail";
        System.out.println(result);

    }
}