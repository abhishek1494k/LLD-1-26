package mergesort;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class Sorter implements Callable<List<Integer>> {         // Callable because it RETURNS the sorted list (Runnable can't return)

    private List<Integer> list;                                  // the part this task must sort
    private ExecutorService executorService;                     // shared pool, used to create sub-tasks

    public Sorter(List<Integer> list, ExecutorService executorService) {
        this.list = list;
        this.executorService = executorService;
    }

    @Override
    public List<Integer> call() throws Exception {               // runs on a pool thread

        if (list.size() <= 1) return list;                       // base case: 0 or 1 element is already sorted

        int mid = list.size() / 2;                               // cut the list into two halves
        List<Integer> leftHalf = list.subList(0, mid);
        List<Integer> rightHalf = list.subList(mid, list.size());

        Sorter leftSorter = new Sorter(leftHalf, executorService);     // one smaller task per half
        Sorter rightSorter = new Sorter(rightHalf, executorService);

        Future<List<Integer>> leftFuture = executorService.submit(leftSorter);    // both halves are sorted at the same time
        Future<List<Integer>> rightFuture = executorService.submit(rightSorter);

        List<Integer> leftSorted = leftFuture.get();             // WAIT for the left half (blocking)...
        List<Integer> rightSorted = rightFuture.get();           // ...and the right half; this thread is stuck but still holds
                                                                 // its pool thread -> with a small fixed pool this is where it deadlocks

        return merge(leftSorted, rightSorted);                   // combine and return to whoever is waiting on us
    }

    private List<Integer> merge(List<Integer> left, List<Integer> right) {   // combine two sorted lists into one sorted list
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;                                        // i -> position in left, j -> position in right

        while (i < left.size() && j < right.size()) {            // compare the fronts, take the smaller, move that pointer
            if (left.get(i) <= right.get(j)) result.add(left.get(i++));
            else result.add(right.get(j++));
        }

        while (i < left.size()) result.add(left.get(i++));       // one list ran out -> copy the rest of the other
        while (j < right.size()) result.add(right.get(j++));

        return result;
    }
}
