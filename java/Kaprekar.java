import java.util.Scanner;
public class Kaprekar{
    public static void main(String [] args)
    {
        int x,temp,count=0,y,p;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");                
        x=sc.nextInt();
        temp=x*x;
        y=x;
        while(x>0)
        {
          x=x/10;
          count++; 
        }
        p=(int)Math.pow(10,count);
        int s=temp%p;
        int r=temp/p;
        if(s+r==y)
        {
            System.out.println("kaprekar");
        }
        else{
            System.out.println("Not");
        }
    }
}