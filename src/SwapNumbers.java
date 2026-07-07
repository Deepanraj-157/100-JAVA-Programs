import java.util.Scanner;

public class SwapNumbers {
    public static void main(String args[]){
        int x,y;
        System.out.print("Enter x and y value : ");
        Scanner in=new Scanner(System.in);
        x=in.nextInt();
        y=in.nextInt();
        System.out.println("Before Swapping x="+x+"y="+y);
        x=x+y;
        y=x-y;
        x=x-y;
        System.out.print("After Scapping x="+x+"y="+y);

    }
}
