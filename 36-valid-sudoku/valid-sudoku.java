class Solution {
public boolean isValidSudoku(char[][] board) {
    List<Set<Character>> rows = new ArrayList<>(), cols = new ArrayList<>(), boxes = new ArrayList<>();
    for (int i = 0; i < 9; i++) {
        rows.add(new HashSet<>());
        cols.add(new HashSet<>());
        boxes.add(new HashSet<>());
    }
    for (int r = 0; r < 9; r++) {
        for (int c = 0; c < 9; c++) {
            char d = board[r][c];
            if (d == '.') continue;
            int b = (r / 3) * 3 + c / 3;
            if (rows.get(r).contains(d) || cols.get(c).contains(d) || boxes.get(b).contains(d)) {
                return false;
            }
            rows.get(r).add(d);
            cols.get(c).add(d);
            boxes.get(b).add(d);
        }
    }
    return true;
}
}