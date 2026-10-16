import java.util.Locale;

public class Problem04_ClassMarksGridAnalysis {
    public static void analyzeMarks(String[] names, int[][] marks) {
        if (names == null || marks == null
                || names.length == 0
                || names.length != marks.length) {
            throw new IllegalArgumentException(
                    "Provide matching, non-empty names and marks.");
        }

        if (marks[0] == null || marks[0].length == 0) {
            throw new IllegalArgumentException(
                    "At least one subject is required.");
        }

        int subjectCount = marks[0].length;
        long[] subjectTotals = new long[subjectCount];

        int topperIndex = 0;
        long highestTotal = -1;

        System.out.print("Totals ");

        for (int row = 0; row < marks.length; row++) {
            if (marks[row] == null
                    || marks[row].length != subjectCount) {
                throw new IllegalArgumentException(
                        "All students must have the same subjects.");
            }

            long total = 0;

            for (int column = 0; column < subjectCount; column++) {
                total += marks[row][column];
                subjectTotals[column] += marks[row][column];
            }

            if (row > 0) {
                System.out.print(", ");
            }

            System.out.print(names[row] + " " + total);

            if (total > highestTotal) {
                highestTotal = total;
                topperIndex = row;
            }
        }

        System.out.println();
        System.out.print("averages ");

        for (int column = 0; column < subjectCount; column++) {
            if (column > 0) {
                System.out.print(", ");
            }

            double average =
                    (double) subjectTotals[column] / marks.length;

            System.out.printf(Locale.US, "%.2f", average);
        }

        System.out.println();

        System.out.println(
                "topper " + names[topperIndex]
                        + " (" + highestTotal + ")");
    }

    public static void main(String[] args) {
        String[] names = {"Asha", "Ravi", "Neha"};

        int[][] marks = {
                {78, 85, 90},
                {88, 92, 79},
                {65, 70, 95}
        };

        analyzeMarks(names, marks);
    }
}