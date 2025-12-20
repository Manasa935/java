import java.util.Scanner;
public class Palindrome_int {
    public static void main(String[] args) {
        int r,sum=0,temp;    
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter the number");
            int n = sc.nextInt();
            temp = n;
            while (n > 0) {
                r = n % 10;  //getting remainder  
                sum = (sum * 10) + r;
                n = n / 10;
            }
            if (temp == sum)
                System.out.println("palindrome number ");
            else
                System.out.println("not palindrome");
        }
    }
}
