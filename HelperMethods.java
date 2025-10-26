public class HelperMethods {
    public static boolean[] copyOf(boolean[] original) {
        boolean[] copy;

        if (original == null) {
            throw new IllegalArgumentException();
        }
        copy = new boolean[original.length];
        for (int i = 0; i < copy.length; i++) {
            copy[i] = original[i];
        }

        return copy;
    }
}
