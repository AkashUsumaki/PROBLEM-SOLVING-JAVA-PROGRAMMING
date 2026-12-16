
import java.util.Arrays;
class areSheetsEqual {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }
    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }
    public static void main(String[] args) {
        Object[][] sheet1 = {
            {"John", 100, new Object[]{10, 20}},
            {"Alex", 200, new Object[]{30, 40}}
        };

        Object[][] sheet2 = {
            {"John", 100, new Object[]{10, 20}},
            {"Alex", 200, new Object[]{30, 40}}
        };

        System.out.println(areSheetsEqual(sheet1, sheet2));

        System.out.println(sheetDigest(sheet1));
        System.out.println(sheetDigest(sheet2));
    }
}
