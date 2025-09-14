import java.util.Scanner;

public class Amfact{
    public static void main(String [] args)
    {
        int x,i,sum=0,temp,fact=1;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        x=sc.nextInt();
       while(x>0)
        {
            temp=x%10;
            x=x/10;
             for(i=1;i<=temp;i++)
             {
                 fact=fact*i;
             }
            sum=sum+fact;
        }
    
        
            System.out.println(sum);
    
        
    }
}