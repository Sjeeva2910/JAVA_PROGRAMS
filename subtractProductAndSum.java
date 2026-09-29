import java.util.Scanner;

public class SubtractProductAndSum {

    public int subtractProductAndSum(int n) {
        int temp = n;
        int sum = 0;
        int mul = 1;

        while(temp != 0) {
            int digit = temp % 10;
            temp = temp / 10;
            sum = sum + digit;
            mul = mul * digit;
        }

        int result = mul - sum;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        SubtractProductAndSum obj = new SubtractProductAndSum();

        int result = obj.subtractProductAndSum(n);

        System.out.println(result);

        sc.close();
    }
}