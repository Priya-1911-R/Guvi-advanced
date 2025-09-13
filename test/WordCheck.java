package test;

public class WordCheck {
    static char[][] board = {
        {'A','B','C','E'},
        {'S','F','C','S'},
        {'A','D','E','E'}
    };

    static String word = "ABCCED";   // word to search
    static int rows = board.length;
    static int cols = board[0].length;

    public static void main(String[] args) {
        if (!exist()) {
            System.out.println("Word not found");
        }
    }

    static boolean exist() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfs(r, c, 0, "")) return true;
            }
        }
        return false;
    }

    static boolean dfs(int r, int c, int index, String path) {
        // If finished
        if (index == word.length()) {
            System.out.println("Found full word: " + path);
            return true;
        }

        // Check bounds + mismatch
        if (r < 0 || c < 0 || r >= rows || c >= cols || board[r][c] != word.charAt(index)) {
            return false;
        }

        // Add current char
        char temp = board[r][c];
        String newPath = path + temp;
        System.out.println("Checking: " + newPath);

        board[r][c] = '#'; // mark visited

        boolean found = dfs(r+1, c, index+1, newPath) ||
                        dfs(r-1, c, index+1, newPath) ||
                        dfs(r, c+1, index+1, newPath) ||
                        dfs(r, c-1, index+1, newPath);

        board[r][c] = temp; // backtrack
        return found;
    }
}
