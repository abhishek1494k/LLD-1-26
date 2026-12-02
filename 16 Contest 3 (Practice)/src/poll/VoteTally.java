package poll;


public class VoteTally {
    private int totalVotes;

    public synchronized void countOne() {
        totalVotes++;
    }

    public synchronized int getTotalVotes() {
        return totalVotes;
    }
}
