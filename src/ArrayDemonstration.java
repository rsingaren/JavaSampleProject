import java.util.Arrays;
public class ArrayDemonstration {
    public static void main(String[] args) {
        int[] arr = {6, 2, 4, 3, 5};
        for (int x : arr){
            System.out.println(x);
        }
        Arrays.sort(arr);
        for (int x : arr){
            System.out.println(x);
        }
        Arrays.fill(arr, 0);
        for (int x : arr){
            System.out.println(x);
        }
    }
}
