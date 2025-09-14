import java.util.Scanner;

public class palindrome{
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
            sum=10*sum+temp;
        }
    
        if(sum==y)
        {
            System.out.println(sum+" palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
        
    }
}