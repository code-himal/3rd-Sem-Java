public class sum_array {
    public static void main(String[] args) {
        double[] arr = new double[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        double sum = 0;
        for (double num : arr) {
            sum+=num;
        }
        System.out.println("Sum of all values = " + sum);
    }
}
