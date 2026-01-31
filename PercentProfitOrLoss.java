// WAJP to take Cost Price (CP) and Selling Price (SP) from user and print percentage Profit or percentage
//  Loss in the transaction.

import java.util.Scanner;

public class PercentProfitOrLoss {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Cost price(CP) :");
        int cp=sc.nextInt();
        System.out.println("Enter sell price(SP):");
        int sp=sc.nextInt();
        int Value=sp-cp;
        if(sp>cp){
            
            int profitPerCentage=(Value*100)/cp;
            System.out.println("Profit % is : "+profitPerCentage+" %");
        }else{
            int lossPercentage=(Value*100)/cp;
            System.out.println("Loss % is : "+lossPercentage+" %");
        }
            
        
    }
}
