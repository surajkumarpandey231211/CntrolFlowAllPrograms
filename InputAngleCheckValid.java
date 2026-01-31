// AmazonQueue
// WAJP to take three angles of a triangle from user and print whether the
// triangle is valid or not using if–else statement.

import java.util.Scanner;
public class InputAngleCheckValid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Angle 1 : ");
        int angle1=sc.nextInt();
        System.out.println("Enter the Angle 2 : ");
        int angle2=sc.nextInt();
        System.out.println("Enter the Angle 3 : ");
        int angle3=sc.nextInt();
        if((angle1+angle2+angle3)==180 && angle1 > 0 && angle2 >0 && angle3 >0){
            System.out.println("Trangl can formed ");
        }
        else{
            System.out.println("Can't formed the trangle: ");
        }    
    }
}
