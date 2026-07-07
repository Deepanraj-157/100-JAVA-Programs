import java.util.Scanner;

public class SwapNumber {
    public static void main(String args[]){
        int x,y,tmp;
        System.out.println("Enter x and y value : ");
        Scanner in=new Scanner(System.in);
        x=in.nextInt();
        y=in.nextInt();
        System.out.println("Before Swappin x = "+x+"\ny = "+y);
        tmp=x;
        x=y;
        y=tmp;
        System.out.println("After Swapping x = "+x+"\ny = "+y);
    }
}
