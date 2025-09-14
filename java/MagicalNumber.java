import java.util.Scanner;

public class MagicalNumber{
    public static void main(String [] args)
    {
        int x,y,sum=0,temp;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        x=sc.nextInt();
        y=x;
        while(x>0)
        {
            temp=x%10;
            x=x/10;
            sum=sum+temp;
        }
        if(y%sum==0)
        {
            System.out.println("Magical Number");
        }
        else{
            System.out.println("Not a Magical Number");
        }
    }
}