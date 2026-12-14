class Solution {
    public int findNumbers(int[] nums) {
        int countEven= 0;

        for(int i = 0; i < nums.length; i++){
            int num = nums[i];
            int count = 0;
            while(num != 0){
                num = num / 10;
                count++;
            }
            if(count % 2 == 0){
                countEven++;
            }
        }
        return countEven;
    }
}
//Math.log10(num) + 1 --> Shortcut to find the digits of a number

// T:O(n*logbase10(m)) = O(n)
// S:O(1)
