// WAJP to take three sides of a triangle and print whether it is a valid triangle or
//  not using if–else statement.
import java.util.Scanner;

public class TranglIsValidOrNot {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the side 1 : ");
        int side1=sc.nextInt();
        System.out.println("Enter the side 2 : ");
        int side2=sc.nextInt();
        System.out.println("Enter the side 3 : ");
        int side3=sc.nextInt();
        if((side1+side2)>side3 && (side2+side3)>side1 && (side1+side3)>side2){
            System.out.println("Can formed the trangle: ");
        }
        else{
            System.out.println("Can't formed the trangle: ");
        }    
    }
}
