import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int count;
        long[] perfect;
        while (sc.hasNextLine()) {
            count = 0;
            long n = Long.parseLong(sc.nextLine());
            for (long i = 2; i <= n; i++) {
                if (isPerfect(i)){
                    count++;
                }
            }
            perfect = new long[count];
            int j=0;
            for (long i = 2; i <= n; i++) {
                if (isPerfect(i)) {
                    perfect[j] = i;
                    j++;
                }
            }
            System.out.print(count + ", ");
            for (int i = 0; i < count; i++){
                System.out.print(perfect[i] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
    public static boolean isPerfect (long n) {
        long sum = 0;
        for (long i = 1; i < n; i++) {
            if (n % i == 0) sum+=i;
        }
        return sum == n;
    }
}
