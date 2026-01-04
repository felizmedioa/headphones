package o1;

public final class y extends Exception {
    public y(Exception exc) {
        super("Error thrown initializing StaticLayout " + exc.getMessage(), exc);
    }
}
