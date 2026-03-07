package Baitap;
//1. Viết method kiểm tra số nguyên tố
//2. Tìm tất cả số nguyên tố từ 1 đến N
//3. Lưu vào mảng và in ra
//4. Đếm số lượng số nguyên tố tìm được

public class PrimeNumber {
    static int primeCount = 0;

    public static boolean isPrime(int n) {
        // TODO: Check if number is prime
        // Hint: Check divisibility from 2 to sqrt(number)
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void findPrimes(int n) {
        // TODO: Find all primes from 1 to n
        // TODO: Store in array and print
        int count = 0;
        System.out.print("Các số nguyên tố từ 1 đến " + n + ": ");

        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
                count++;
            }
        }

        System.out.println("\nTổng số nguyên tố: " + count);
    }
}
