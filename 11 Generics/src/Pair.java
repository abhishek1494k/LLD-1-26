public class Pair<T,V> {
    T x;
    V y;

    public Pair() {
    }

    public Pair(T x, V y) {
        this.x = x;
        this.y = y;
    }

    public T getX() {
        return x;
    }

    public V getY() {
        return y;
    }

    public void setX(T x) {
        this.x = x;
    }

    public void setY(V y) {
        this.y = y;
    }

    public static <S> void doSomething(S x){
        System.out.println(x);
    }
    // T and V are chosen per object: new Pair<String, Double>() sets T = String.
    // A static method belongs to the class, not to any object, so there is no T for it to use.
    // The type is decided per call, not per object.
    // Pair.doSomething("hello");   // S = String
    // Pair.doSomething(42);        // S = Integer
    // Pair.doSomething(3.5);       // S = Double
    
}

