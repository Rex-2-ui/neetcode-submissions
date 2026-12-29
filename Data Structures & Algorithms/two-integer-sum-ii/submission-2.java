class Solution {
        public int[] twoSum(int[] numbers, int target) {
                int left = 0;
                        int right = numbers.length - 1;

                                while (left < right) {
                                            int sum = numbers[left] + numbers[right];

                                                        if (sum < target) {
                                                                        left++;              // need a bigger sum
                                                                                    } else if (sum > target) {
                                                                                                    right--;             // need a smaller sum
                                                                                                                } else {
                                                                                                                                return new int[] {left + 1, right + 1}; // 1-indexed
                                                                                                                                            }
                                                                                                                                                    }
                                                                                                                                                            return new int[0];           // never happens here
                                                                                                                                                                }
                                                                                                                                                                }
