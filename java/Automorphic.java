import java.util.Scanner;

public class Automorphic{
    public static void main(String [] args)
    {
        int x,temp,count=0,y,p;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");                  //(Logic====square the number and square mod 10^no.of digits==number))
        x=sc.nextInt();
        temp=x*x;
        y=x;
        while(x>0)
        {
          x=x/10;
          count++; 
        }
        p=temp%(int)Math.pow(10,count);//base power no.of digits
        if(p==y)                           
        {
            System.out.println("Automorphic");
        }
        else{
            System.out.println("NOT");
        }
        
    }
}