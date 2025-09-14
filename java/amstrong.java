import java.util.Scanner;

public class amstrong{
    public static void main(String [] args)
    {
        int x,y,sum=0,temp,count=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        x=sc.nextInt();
        y=x;
        while(x>0)
        {
            x=x/10;
            count++;
        }
        x=y;
        while(x>0)
        {
            temp=x%10;
            x=x/10;
            sum=sum+(int)Math.pow(temp,count);
        }
    
        if(sum==y)
        {
            System.out.println(sum+" amstrong");
        }
        else{
            System.out.println("Not amstrong");
        }
        
    }
}