package O;

public class m extends RuntimeException {
    public m() {
        this((String) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(String str) {
        super(str != null ? str.toString() : "The operation has been canceled.");
    }
}
