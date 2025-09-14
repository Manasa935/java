import java.util.Scanner;
public class Array{
    public static void main(String [] args){
        int sum=0, count=0;
        int A[]=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<A.length;i++){
            A[i]=sc.nextInt();
           
        }
       //sum of even indexed elements
        for(int i=0; i<=A.length-1;i+=2)
        {
            sum+=A[i];
        }
        System.out.println("sum: "+sum);
        //search an element
        for(int i=0; i<=A.length-1;i++)
        {
            if(sum==A[i])
            {
                System.out.println("element found at index: "+i);
                count++;
                break;
            }    
        }
        if(count==0)
        {
            System.out.println("not found");
        }
        //duplicate elements
        for(int i=0;i<A.length;i++){
            for(int j=i+1;j<A.length;j++){
                if(A[i]==A[j] ){
                    System.out.println("Duplicate element: "+A[i]);
                    break;
                }
            }
        }
        
           

        
        


    }
}