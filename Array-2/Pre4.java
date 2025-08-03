public class Pre4 {

    public int[] pre4(int[] nums) {
        int index = 0;

        while (index < nums.length && nums[index] != 4) {
            index++;
        }

        int[] result = new int[index];
        for (int i = 0; i < index; i++) {
            result[i] = nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Pre4 obj = new Pre4();
        // Test cases
        System.out.println(java.util.Arrays.toString(obj.pre4(new int[]{1, 2, 4, 1}))); // [1, 2]
        System.out.println(java.util.Arrays.toString(obj.pre4(new int[]{3, 1, 4})));    // [3, 1]
        System.out.println(java.util.Arrays.toString(obj.pre4(new int[]{1, 4, 4})));    // [1]
    }
}

