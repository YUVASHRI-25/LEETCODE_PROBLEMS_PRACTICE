
class Solution {
    public int[] secondGreaterElement(int[] nums) {

        int n = nums.length;
        int[] ans = new int[n];

        Arrays.fill(ans, -1);

        Stack<Integer> st1 = new Stack<>();
        Stack<Integer> st2 = new Stack<>();
        Stack<Integer> temp = new Stack<>();

        for (int i = 0; i < n; i++) {

            int x = nums[i];

            while (!st2.isEmpty() &&
                   nums[st2.peek()] < x) {

                int index = st2.pop();
                ans[index] = x;
            }

            while (!st1.isEmpty() &&
                   nums[st1.peek()] < x) {

                temp.push(st1.pop());
            }

            while (!temp.isEmpty()) {
                st2.push(temp.pop());
            }

            st1.push(i);
        }

        return ans;
    }
}
