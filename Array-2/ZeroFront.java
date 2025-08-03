public class ZeroFront {

    public static int[] zeroFront(int[] nums) {
        int[] result = new int[nums.length];
        int zeroIndex = 0;

        // First pass: Fill zeros at the front
        for (int num : nums) {
            if (num == 0) {
                result[zeroIndex++] = 0;
            }
        }

        // Second pass: Fill non-zeros after the zeros
        for (int num : nums) {
            if (num != 0) {
                result[zeroIndex++] = num;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        // Test cases
        System.out.println(java.util.Arrays.toString(zeroFront(new int[]{1, 0, 0, 1})));     // [0, 0, 1, 1]
        System.out.println(java.util.Arrays.toString(zeroFront(new int[]{0, 1, 1, 0, 1})));  // [0, 0, 1, 1, 1]
        System.out.println(java.util.Arrays.toString(zeroFront(new int[]{1, 0})));           // [0, 1]
    }
}

