import java.util.Arrays;

class Main6 {

    static boolean areSheetsEqual(Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Java", 90, new Object[]{"A", 10}},
            {"Python", 85, new Object[]{"B", 20}}
        };

        Object[][] sheet2 = {
            {"Java", 90, new Object[]{"A", 10}},
            {"Python", 85, new Object[]{"B", 20}}
        };

        System.out.println("Sheets equal: " +
                areSheetsEqual(sheet1, sheet2));

        System.out.println("Sheet 1 digest: " +
                sheetDigest(sheet1));

        System.out.println("Sheet 2 digest: " +
                sheetDigest(sheet2));
    }
}