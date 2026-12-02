package synchronization;

public class Value {                                             // the SHARED data: changed by many threads -> needs synchronization
    private int x;

    public Value(int x) {
        this.x = x;
    }

    public int getX() {                                          // read
        return x;
    }

    public void setX(int x) {                                    // write; getX() then setX() is NOT atomic -> callers must lock around both
        this.x = x;
    }
}
