import java.util.Arrays;
class firstDiff {
    static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }
    public static void main(String[] args) {
        byte[] primary = {10, 20, 30, 40};
        byte[] replica = {10, 20, 50, 40};
        System.out.println(firstDiffIndex(primary, replica));
    }
}
