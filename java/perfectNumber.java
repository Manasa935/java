import java.util.Scanner;
public class perfectNumber{
    public static void main(String [] args)
    {
        int i, n,sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        n=sc.nextInt();
        for(i=1;i<n;i++)
        {
            if(n%i==0)
            {
                System.out.println(i);
                sum=sum+i;
            }
        }
        if(n==sum)
        {
            System.out.println("perfect number");
        }
        else{
            System.out.println("Not perfect");
        }
    }
}