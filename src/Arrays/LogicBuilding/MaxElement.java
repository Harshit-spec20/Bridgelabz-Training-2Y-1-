package Arrays.LogicBuilding;

public class MaxElement {

    static int maxValue(int [] arr) {
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    static void printMax(int max) {
        System.out.println("Maximum element is: " + max);
    }

    public static void main(String[] args) {
        int[] arr = {25, 10, 45, 18, 90, 60};

        int max = maxValue(arr);
        printMax(max);
    }
}