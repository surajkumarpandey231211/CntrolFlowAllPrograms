// WAJP to take a year input from user and print whether it is a Leap Year or NOT.
import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enther the valid year: ");
        int year=sc.nextInt();
        if(year % 400==0 &&  year %100 !=0 || year % 4 == 0){
            System.out.println("Leap yaar");
        }else{
            System.out.print("Not a leap year");
        }
    }
}
