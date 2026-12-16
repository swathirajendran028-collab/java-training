import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[] = new int[10];
        System.out.println("Enter 5 subject marks:");
        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("How many subjects to insert?");
        int n = sc.nextInt();
        System.out.println("Enter new subject marks:");
        for (int i = 0; i < n; i++) {
            a[5 + i] = sc.nextInt();
        }
        System.out.print("All subject marks:");
        for (int i = 0; i < 5 + n; i++) {
            System.out.print(a[i] + " , ");
        }
    }
}
