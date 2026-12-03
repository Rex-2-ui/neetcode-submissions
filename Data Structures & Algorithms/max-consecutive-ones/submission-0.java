
class Solution {
        // Longest run of consecutive 1's
            public int findMaxConsecutiveOnes(int[] nums) {
                    int best = 0, cur = 0;
                            for (int n : nums) {
                                        cur = (n == 1) ? cur + 1 : 0;
                                                    best = Math.max(best, cur);
                                                            }
                                                                    return best;
                                                                        }

                                                                            // Total count of 1's
                                                                                public int countOnes(int[] nums) {
                                                                                        int count = 0;
                                                                                                for (int n : nums) {
                                                                                                            count += n;
                                                                                                                    }
                                                                                                                            return count;
                                                                                                                                }
                                                                                                                                }
