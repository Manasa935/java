import java.util.Scanner;
public class prime{
    public static void main(String [] args)
    {
        int i, x, count=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        x=sc.nextInt();
        for(i=2;i<=x;i++)
        {
            if(x%i==0)
            {
                count++;
            }
        }
        if(count==1){
            System.out.println("is prime");
        }
        else{
            System.out.println("NOT");
        }
    }
}