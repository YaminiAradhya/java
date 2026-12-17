import java.util.Arrays;

class Main3 {

    static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40};

        byte[] replica = {10, 20, 35, 40};

        int result = firstDiffIndex(primary, replica);

        System.out.println("First difference index: " + result);

        byte[] a = {10, 20, 30};

        byte[] b = {10, 20, 30};

        System.out.println("Identical arrays: " + firstDiffIndex(a, b));

        byte[] c = {10, 20};

        System.out.println("Prefix difference: " + firstDiffIndex(a, c));
    }
}