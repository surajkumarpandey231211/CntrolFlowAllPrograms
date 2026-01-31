// WAJP to print “all are equal” if all values are same, otherwise print biggest of three numbers
//  using if–else statement.

public class BiggestOfThree {
    public static void main(String[] args) {
        int a=312;
        int b=121;
        int c=212;
        if(a==b && b==c){
            System.out.println("All are same");
        }
        else if(a>b && a>c){
            System.out.println("a is big "+a);
        }
        else if(b>c){
            System.out.println("b is big "+b);
        }
        else{
            System.out.println("c is big "+c);
        }
    }
    
}
