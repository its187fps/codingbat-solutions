public class ModThree {

    public boolean modThree(int[] nums) {
        for (int i = 0; i < nums.length - 2; i++) {
            boolean firstEven = nums[i] % 2 == 0;
            boolean secondEven = nums[i + 1] % 2 == 0;
            boolean thirdEven = nums[i + 2] % 2 == 0;

            if ((firstEven && secondEven && thirdEven) || 
                (!firstEven && !secondEven && !thirdEven)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ModThree mt = new ModThree();
        System.out.println(mt.modThree(new int[]{2, 1, 3, 5}));  // true
        System.out.println(mt.modThree(new int[]{2, 1, 2, 5}));  // false
        System.out.println(mt.modThree(new int[]{2, 4, 2, 5}));  // true
        System.out.println(mt.modThree(new int[]{1, 3, 5}));     // true
        System.out.println(mt.modThree(new int[]{0, 2, 4}));     // true
        System.out.println(mt.modThree(new int[]{1, 2, 3}));     // false
    }
}

