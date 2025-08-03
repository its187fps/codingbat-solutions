public class TripleUp {

    public boolean tripleUp(int[] nums) {
        for (int i = 0; i < nums.length - 2; i++) {
            if (nums[i + 1] == nums[i] + 1 && nums[i + 2] == nums[i + 1] + 1) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        TripleUp obj = new TripleUp();
        System.out.println(obj.tripleUp(new int[]{1, 4, 5, 6, 2})); // true
        System.out.println(obj.tripleUp(new int[]{1, 2, 3}));       // true
        System.out.println(obj.tripleUp(new int[]{1, 2, 4}));       // false
        System.out.println(obj.tripleUp(new int[]{3, 5, 6, 7}));    // true
        System.out.println(obj.tripleUp(new int[]{9, 8, 7}));       // false
    }
}

