package mergesort;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Class demo: merge sort where every half is sorted by a separate task in the pool
public class ClientSorter {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> arr = new ArrayList<>();                   // list to sort -> [2, 1, 3, 2, 10, 4]
        arr.add(2);
        arr.add(1);
        arr.add(3);
        arr.add(2);
        arr.add(10);
        arr.add(4);

        ExecutorService ex = Executors.newFixedThreadPool(2);    // only 2 threads: each Sorter keeps its thread while waiting
                                                                 // for its children -> all threads busy waiting -> HANGS (deadlock), stop from the IDE
//        ExecutorService ex = Executors.newCachedThreadPool();  // cached pool adds threads when needed -> finishes

        Sorter sorter = new Sorter(arr, ex);                     // one task for the whole list; it gets the pool to create sub-tasks

        Future<List<Integer>> future = ex.submit(sorter);        // a pool thread runs sorter.call(); Future = receipt for the result

        System.out.println(future.get());                        // main waits here for the sorted list, then prints it
    }
}
