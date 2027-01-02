import java.util.ArrayList;
import java.util.List;

/** Compares two versions of a file, line by line. */
public class DiffEngine {
    public List<String> diff(List<String> oldLines, List<String> newLines) {
        int n = oldLines.size();
        int m = newLines.size();
        int[][] lcs = new int[n + 1][m + 1];

        // fill the table from the bottom right corner
        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                if (oldLines.get(i).equals(newLines.get(j))) {
                    lcs[i][j] = 1 + lcs[i + 1][j + 1];
                } else {
                    lcs[i][j] = Math.max(lcs[i + 1][j], lcs[i][j + 1]);
                }
            }
        }

        // walk through the table to build the result
        List<String> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < n && j < m) {
            if (oldLines.get(i).equals(newLines.get(j))) {
                result.add("  " + oldLines.get(i));
                i++;
                j++;
            } else if (lcs[i + 1][j] >= lcs[i][j + 1]) {
                result.add("- " + oldLines.get(i++));
            } else {
                result.add("+ " + newLines.get(j++));
            }
        }
        while (i < n) result.add("- " + oldLines.get(i++));
        while (j < m) result.add("+ " + newLines.get(j++));
        return result;
    }
}