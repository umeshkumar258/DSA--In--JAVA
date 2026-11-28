
import java.util.Arrays;
// import java.util.Collections;

public class InBuiltSort {
    public static void main(String[] args) {

        Integer[] arr = {33, 3, 44, 22, 3, 223, 332};

        Arrays.sort(arr);

        // Arrays.sort(arr, Collections.reverseOrder());

        System.out.println(Arrays.toString(arr));
    }
}
