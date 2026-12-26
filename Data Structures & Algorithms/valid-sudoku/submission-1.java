

class Solution {
    public boolean isValidSudoku(char[][] board) {
            Set<String> seen = new HashSet<>();

                    for (int r = 0; r < 9; r++) {
                                for (int c = 0; c < 9; c++) {
                                                char d = board[r][c];
                                                                if (d == '.') continue;          // empty cell

                                                                                int box = (r / 3) * 3 + c / 3;   // boxes numbered 0-8

                                                                                                // add() returns false if it's already there
                                                                                                                if (!seen.add(d + " in row " + r) ||
                                                                                                                                    !seen.add(d + " in col " + c) ||
                                                                                                                                                        !seen.add(d + " in box " + box)) {
                                                                                                                                                                            return false;
                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                        return true;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            }
