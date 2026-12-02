public class Client {

    public static void main(String[] args) {
        // WITHOUT generics: x and y are Object -> can hold anything
//        ObjectPair p = new ObjectPair(); // x,y
//
//        p.setX("abc");
//        p.setY(20);
//
//        // Compiles fine, but crashes at RUNTIME (ClassCastException):
//        // x holds a String "abc", not an Integer. The compiler cannot catch this.
//        int x = (int) p.getX();

        // WITH generics: types are fixed when the object is created
        Pair<String, Double> p1 = new Pair<>();
        p1.setX("ABC");
        p1.setY(23.0);

        // No cast needed: getX() returns String, getY() returns Double
        System.out.println(p1.getX());
        System.out.println(p1.getY());

        // Static variable is shared across different generic types
        Pair<Integer, Integer> p2 = new Pair<>(1, 2);


        // Static generic method: S decided per call
        Pair.doSomething("hello");
        Pair.doSomething(42);
    }
}
