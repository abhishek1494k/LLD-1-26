package callables;

import java.util.concurrent.Callable;

public class NumberMultiplier implements Callable<Integer> {     // Callable<Integer> = a task that RETURNS an Integer

    int val;

    public NumberMultiplier(int val) {
        this.val = val;
    }

    @Override
    public Integer call() throws Exception {                     // call() may throw checked exceptions (run() cannot);
        return val * 2;                                          // the result reaches main through future.get()
    }                                                            // an exception here comes back from get() as ExecutionException
}
