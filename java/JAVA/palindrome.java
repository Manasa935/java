
import java.util.Scanner;
class palindrome{
    public static void main(String args[]){
        
        try (Scanner sc = new Scanner(System.in)) {
            String s = sc.nextLine();
            boolean isPalindrome = true;
            for (int i = 0; i < s.length() / 2; i++) {
                if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                    isPalindrome = false;
                    break;
                }
            }
            if (isPalindrome) {
                System.out.println("it is a palindrome");
            } else {
                System.out.println("not a palindrome");
            }
        }
    }

}

