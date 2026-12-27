

class Solution {
    public int longestConsecutive(int[] nums) {
            Set<Integer> set = new HashSet<>();
                    for (int n : nums) {
                                set.add(n);              // also removes duplicates
                                        }

                                                int longest = 0;
                                                        for (int n : set) {
                                                                    if (set.contains(n - 1)) continue; // not a start

                                                                                int length = 1;
                                                                                            while (set.contains(n + length)) {
                                                                                                            length++;            // keep walking up
                                                                                                                        }
                                                                                                                                    longest = Math.max(longest, length);
                                                                                                                                            }
                                                                                                                                                    return longest;
                                                                                                                                                        }
                                                                                                                                                        }