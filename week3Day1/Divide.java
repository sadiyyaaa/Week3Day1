import java.util.Scanner;
public class Divide { 
    public static void main(String[] args) {
        Scanner input =new Scanner (System.in);
        System.out.println("A");
        int a = input.nextInt();
        System.out.println('B');
        int b = input.nextInt();
        try{
            int c= a/b;
            System.out.println(c);
        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by zero");
        }
    }  
}