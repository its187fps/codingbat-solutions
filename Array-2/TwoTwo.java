public class TwoTwo {

    public boolean twoTwo(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 2) {
                if ((i > 0 && nums[i - 1] == 2) || (i < nums.length - 1 && nums[i + 1] == 2)) {
                    continue;
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(twoTwo(new int[]{4, 2, 2, 3}));   // true
        System.out.println(twoTwo(new int[]{2, 2, 4}));      // true
        System.out.println(twoTwo(new int[]{2, 2, 4, 2}));   // false
        System.out.println(twoTwo(new int[]{1, 3, 2}));      // false
        System.out.println(twoTwo(new int[]{2, 2, 2, 2}));   // true
    }
}

