// WAJP to take a character input and print whether it is uppercase, lowercase,
//  or other using if–else statement.
import java.util.Scanner;

public class CheckUpperCaseLowercase {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the character :");
        char ch=sc.next().charAt(0);
        if(ch >= 'A' && ch <= 'Z'){
            System.out.println("Uppercase ");
        }
        else if(ch >= 'a' && ch <= 'z'){
            System.out.println("LowerCase ");
        }else{
            System.out.println("Either special character or Numeric values ");
        }
    }
}
