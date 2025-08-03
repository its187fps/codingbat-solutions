public class Scores100 {

    public boolean scores100(int[] scores) {
        for (int i = 0; i < scores.length - 1; i++) {
            if (scores[i] == 100 && scores[i + 1] == 100) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scores100 obj = new Scores100();
        System.out.println(obj.scores100(new int[] {1, 100, 100})); // true
        System.out.println(obj.scores100(new int[] {1, 100, 99, 100})); // false
        System.out.println(obj.scores100(new int[] {100, 1, 100, 100})); // true
    }
}
