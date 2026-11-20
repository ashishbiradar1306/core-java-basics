
package arrays;

import java.util.ArrayList;
import java.util.List;

public class HeapDumpDemo {

    public static void main(String[] args) {

        List<byte[]> memoryList = new ArrayList<>();

        int count = 0;

        while (true) {

            // Allocate 1 MB in heap memory
            memoryList.add(new byte[1024 * 1024]);

            count++;

            if (count % 5 == 0) {
                System.out.println(
                        "Allocated approximately " + count + " MB"
                );
            }
        }
    }
}
