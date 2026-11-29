public class Recommendation {
    private final boolean shouldWalk;
    private final String reason;

    public Recommendation(boolean shouldWalk, String reason) {
        this.shouldWalk = shouldWalk;
        this.reason = reason;
    }

    public boolean shouldWalk() {
        return shouldWalk;
    }

    public String getReason() {
        return reason;
    }
}