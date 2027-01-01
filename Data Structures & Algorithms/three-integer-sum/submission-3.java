

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
            Arrays.sort(nums);
                    List<List<Integer>> result = new ArrayList<>();

                            for (int i = 0; i < nums.length - 2; i++) {
                                        if (nums[i] > 0) break;        // can't reach 0 anymore
                                                    if (i > 0 && nums[i] == nums[i - 1]) continue; // repeat

                                                                int left = i + 1;
                                                                            int right = nums.length - 1;

                                                                                        while (left < right) {
                                                                                                        int sum = nums[i] + nums[left] + nums[right];

                                                                                                                        if (sum < 0) {
                                                                                                                                            left++;
                                                                                                                                                            } else if (sum > 0) {
                                                                                                                                                                                right--;
                                                                                                                                                                                                } else {
                                                                                                                                                                                                                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                                                                                                                                                                                                                                        left++;
                                                                                                                                                                                                                                                            right--;
                                                                                                                                                                                                                                                                                // don't reuse the same second number
                                                                                                                                                                                                                                                                                                    while (left < right && nums[left] == nums[left - 1]) {
                                                                                                                                                                                                                                                                                                                            left++;
                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                            return result;
                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                }