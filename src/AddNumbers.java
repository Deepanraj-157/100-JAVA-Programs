import java.math.BigInteger;
import java.util.Scanner;

public class AddNumbers {
    public static void main(String args[]){
        int x,y,z;
        System.out.println("Enter x and y value: ");
        Scanner in=new Scanner(System.in);
//        x=in.nextInt();
//        y=in.nextInt();
//        z=x+y;
//        System.out.println("Sum of x and y : "+z);
        //for bigger number
        String n1,n2;
        System.out.println("Enter x and y : ");
        n1=in.nextLine();
        n2=in.nextLine();
        BigInteger first=new BigInteger(n1);
        BigInteger second=new BigInteger(n2);
        BigInteger sum=first.add(second);
        System.out.println("Sum of two BigInteger x and y : "+sum);
    }
}
