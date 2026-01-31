// WAJP to take a character input and print whether it is an alphabet or not using if–else statement.

import java.util.Scanner;
public class CheckCharacter {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the character :");
    char ch=sc.next().charAt(0);
    if(ch >= 'a' && ch <='z' || ch >='A' && ch <='Z'){
        System.out.println("Alphabet");
    }
    else if(ch >= '0' && ch <= '9'){
        System.out.println("Number");
    }
    else {
        System.out.println("Special character");
    }
  }  
}
