package poll;


public final class Vote {
    private static int voteCounter;

    private final String voteId;
    private final String candidate;

    public Vote(String candidate) {
        if (candidate == null || candidate.isBlank()) {
            throw new InvalidVoteException("Candidate cannot be null or blank");
        }
        this.voteId = "V-" + nextVoteNumber();
        this.candidate = candidate;
    }

    private static synchronized int nextVoteNumber() {
        return ++voteCounter;
    }

    public String getVoteId() {
        return voteId;
    }

    public String getCandidate() {
        return candidate;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Vote vote)) return false;
        return voteId.equals(vote.voteId);
    }

    @Override
    public int hashCode() {
        return voteId.hashCode();
    }
}
