class Solution {
        public int[] productExceptSelf(int[] nums) {
                int n = nums.length;
                        int[] result = new int[n];

                                // pass 1: result[i] = product of everything LEFT of i
                                        int left = 1;
                                                for (int i = 0; i < n; i++) {
                                                            result[i] = left;
                                                                        left *= nums[i];   // include this one for the next spot
                                                                                }

                                                                                        // pass 2: multiply in everything RIGHT of i
                                                                                                int right = 1;
                                                                                                        for (int i = n - 1; i >= 0; i--) {
                                                                                                                    result[i] *= right;
                                                                                                                                right *= nums[i];
                                                                                                                                        }
                                                                                                                                                return result;
                                                                                                                                                    }
                                                                                                                                                    }
