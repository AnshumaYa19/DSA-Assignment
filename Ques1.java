public class Ques1 {
    public static boolean isPrime(int num) {
        if (num > 1) {
            if (num == 2) {
                return true;
            } else {
                for (int i = 2; i < Math.sqrt(num); i++) {
                    if (num % i == 0) {
                        return false;
                    }
                }
                return true;
            }

        }
        return false;
    }

    public static void main(String args[]) {
        System.out.println(isPrime(29));
    }
}
