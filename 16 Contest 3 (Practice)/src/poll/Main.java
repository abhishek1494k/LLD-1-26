package poll;

import java.util.ArrayList;
import java.util.List;

// Contest 3 - Q2: Votes counted in parallel with a thread pool + semaphore
public class Main {
    public static void main(String[] args) {
        List<Vote> votes = new ArrayList<>();
        for (int i = 0; i < 100; i++) votes.add(new Vote(i % 2 == 0 ? "Alice" : "Bob"));

        BallotBox<Vote> box = new BallotBox<>(votes);
        System.out.println("Chunks of 10 into 3: " + new BallotBox<>(List.of(1,2,3,4,5,6,7,8,9,10)).split(3));

        PollService service = new PollService(new WorkerLimiter(10), new VoteTally());
        long start = System.currentTimeMillis();
        int total = service.tallyAll(box);
        System.out.println("Total votes: " + total);                              // 100, none lost
        System.out.println("Took ~" + (System.currentTimeMillis() - start) + " ms (max 10 at a time)");
        System.out.println("sumCounts: " + service.sumCounts(List.of(10, 20.5, 30L)));  // 60

        try { new Vote(" "); }
        catch (InvalidVoteException e) { System.out.println("Caught: " + e.getMessage()); }
    }
}
