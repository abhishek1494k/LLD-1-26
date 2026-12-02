abstract public class User {

    // ONE shared copy across all User objects,
    // used to generate unique IDs
    private static int idCounter = 0;

    // static counter — tracks total users created, across ALL constructors
    private static int totalUser = 0;

    // private attributes — encapsulation
    private final String userId;   // final: set once, never changed after creation
    private String name;
    private String contactInfo;

    // default constructor — generates userId even with no other data
    public User(){
        this.userId = generateUniqueId();
        totalUser++;   // every creation path increments this shared counter
    }

    // parameterized constructor
    public User(String name, String contactInfo){
        this.userId = generateUniqueId();
        this.name = name;
        this.contactInfo = contactInfo;
        totalUser++;
    }

    // copy constructor — new identity (new userId), but copies name/contactInfo
    public User(User u){
        this.userId = generateUniqueId();
        this.name = u.name;
        this.contactInfo = u.contactInfo;
        totalUser++;
    }

    // getters/setters — controlled access to private fields
    public void setName(String name){
        this.name = name;
    }

    public void setContactInfo(String contactInfo){
        this.contactInfo = contactInfo;
    }

    public String getName(){
        return name;
    }

    public String getContactInfo(){
        return contactInfo;
    }

    public String getUserId(){
        return userId;
    }

    // exposes the shared static total — same value no matter which instance calls it
    public int getTotalUser(){
        return totalUser;
    }

    // static because it operates on class-level idCounter, not per-instance data
    private static String generateUniqueId(){
        return "U-"+idCounter++;
    }

    // abstract — no implementation here.
    // Forces every concrete subclass (Member, Librarian) to define its own behavior.
    // This is what enables runtime polymorphism later (calling displayDashboard()
    // on a User reference runs whichever subclass's version matches the real object).
    public abstract void displayDashboard();

    public abstract boolean canBorrowBooks();
}