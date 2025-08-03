public class DigitChecker {
    public boolean hasOne(int n) {
        while (n > 0) {
            if (n % 10 == 1) {
                return true;
            }
            n = n / 10;
        }
        return false;
    }

    public static void main(String[] args) {
        DigitChecker checker = new DigitChecker();
        System.out.println(checker.hasOne(10));   // true
        System.out.println(checker.hasOne(22));   // false
        System.out.println(checker.hasOne(220));  // false
    }
}

