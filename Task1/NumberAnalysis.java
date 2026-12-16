
import java.util.Scanner;
class NumberAnalysis {
    static int factorial(int n) {
        if (n == 0)
            return 1;
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, temp, digit;
        int sum = 0, reverse = 0, count = 0;
        int armstrong = 0, prime = 0;
        System.out.print("Enter a number: ");
        num = sc.nextInt();
        temp = num;
        while (temp > 0) {
            digit = temp % 10;
            sum = sum + digit;
            reverse = reverse * 10 + digit;
            armstrong = armstrong + digit * digit * digit;
            count++;
            temp = temp / 10;
        }
        System.out.println("\n===== NUMBER ANALYSIS =====");
        System.out.println("Original Number: " + num);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Reverse Number: " + reverse);
        System.out.println("Digit Count: " + count);
        if (num == reverse)
            System.out.println("Palindrome: Yes");
        else
            System.out.println("Palindrome: No");
        if (num == armstrong)
            System.out.println("Armstrong: Yes");
        else
            System.out.println("Armstrong: No");
        for (int i = 2; i < num; i++) {
            if (num % i == 0)
                prime++;  }
        if (num > 1 && prime == 0)
            System.out.println("Prime: Yes");
        else
            System.out.println("Prime: No");
        System.out.println("Factorial of Digit Sum: " + factorial(sum));
    }
}
