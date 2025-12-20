import java.util.Scanner;
class Reverse{
    public static void main(String args[]){
        //String s="madam";
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
       
        String ans="";
        for(int i=s.length()-1;i>=0;i--)
        {
           ans=ans+s.charAt(i);
        }
        if(ans.equals(s)){
            System.out.println("yes it is palindrome");
        }
        else{
            System.out.println("no it is not palindrome");
        }
        

    }
}