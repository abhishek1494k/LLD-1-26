import java.util.ArrayList;
import java.util.List;

/*
 * CONCEPT: Generics + Inheritance -> Invariance and Wildcards
 *
 * Hierarchy:   Creature  <-  Animal  <-  Dog
 *
 * 1. Inheritance works for normal objects:
 *       Dog IS-A Animal  ->  printName(dog) is fine.
 *
 * 2. Generics are INVARIANT:
 *       List<Dog> is NOT a List<Animal>, even though Dog IS-A Animal.
 *       Each List<X> is treated as its own separate type.
 *       Reason: if allowed, a method taking List<Animal> could add a Cat
 *       into your List<Dog> -> type safety broken.
 *
 * 3. Wildcards (?) fix this:
 *       List<? extends Animal> -> Animal or any SUBCLASS (Dog...)
 *                                 Safe to READ as Animal; cannot ADD (exact type unknown)
 *       List<? super Animal>   -> Animal or any SUPERCLASS (Creature, Object)
 *                                 Safe to ADD an Animal; reads come back as Object
 *       List<?>                -> any type; read as Object only
 *
 * 4. PECS rule: Producer Extends, Consumer Super
 *       List gives you items (you read)  -> ? extends
 *       List takes your items (you add)  -> ? super
 */
public class Client2 {

    // Accepts an Animal -> also accepts any subclass (Dog), thanks to inheritance
    static void printName(Animal animal) {
        System.out.println(animal.getName());
    }

    // Accepts ONLY List<Animal>. A List<Dog> is NOT a List<Animal>,
    // even though Dog IS-A Animal. Generics don't follow inheritance (invariant):
    // List<Animal> and List<Dog> are two unrelated types.
    static void printNames(List<Animal> animals) {
        for (Animal animal : animals) {
            System.out.println(animal.getName());
        }
    }

    // ? extends Animal -> accepts List<Animal>, List<Dog>, ...  (PRODUCER: we only read)
    static void printNames2(List<? extends Animal> animals) {
        for (Animal animal : animals) {          // every item is at least an Animal -> safe to read
            System.out.println(animal.getName());
        }
        // animals.add(new Dog("D3"));          // COMPILE ERROR: list might be List<Cat>; adding is unsafe
    }

    // ? super Animal -> accepts List<Animal>, List<Creature>, List<Object>  (CONSUMER: we add)
    static void addAnimal(List<? super Animal> animals) {
        animals.add(new Animal());               // safe: an Animal fits in a list of Animal or its parents
        animals.add(new Dog("D3"));              // also safe: a Dog IS-A Animal
        // Animal a = animals.get(0);            // COMPILE ERROR: could be List<Object>; get() returns Object
    }

    public static void main(String[] args) {
//        Animal a = new Animal("Tiger");
//        printName(a);        // Will print: Tiger
//
//        Animal a1 = new Dog("Dog");
//        printName(a1);       // Will print: Dog  (a Dog can be used as an Animal)

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog("D1"));
        dogs.add(new Dog("D2"));

        // printNames(dogs);   // COMPILE ERROR: List<Dog> cannot be converted to List<Animal>
        //
        // Why? If it were allowed, printNames could do animals.add(new Animal("Cat")),
        // putting a non-Dog into the dogs list -> type safety broken.

        printNames2(dogs);     // Works: List<Dog> matches List<? extends Animal>

        List<Creature> creatures = new ArrayList<>();
        addAnimal(creatures);  // Works: List<Creature> matches List<? super Animal>
        System.out.println("creatures size = " + creatures.size());

        // addAnimal(dogs);    // COMPILE ERROR: Dog is a SUBclass of Animal, not a super class
    }
}
