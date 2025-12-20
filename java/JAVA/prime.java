import java.util.Scanner;
public class prime {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        int num = sc.nextInt();
        int count = 0;

        // 0 and 1 are not prime numbers
        if (num <= 1) {
            System.out.println(num + " is not a prime number.");
            return;
        }

        // check divisibility and count factors
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        // check prime condition
        if (count == 2)
            System.out.println(num + " is a prime number.");
        else
            System.out.println(num + " is not a prime number.");
    }
}

