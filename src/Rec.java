public class Rec {
    private final boolean shouldWalk;
    private final String reason;

    public Rec(boolean shouldWalk, String reason) {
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