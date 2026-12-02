public class Member extends User {

    // instance field specific to Member — User has no concept of this
    public int borrowedBooksCount;

    // static + final = one shared constant, same for every Member
    private static final int MAX_BORROW_LIMIT = 5;

    // concrete implementation of User's abstract method —
    // MUST be written here because Member is a concrete class (not abstract)
    @Override
    public void displayDashboard(){
        // getName() is inherited from User — Member doesn't have its own 'name' field
        System.out.print("--- DASHBOARD ---");
        System.out.print(getName() + ": Name");
        System.out.print(borrowedBooksCount + ": Borrowed Books");
    }

    // concrete implementation of User's other abstract method
    @Override
    public boolean canBorrowBooks(){
        return borrowedBooksCount < MAX_BORROW_LIMIT;
    }

    // constructor taking only borrowed count
    public Member(int b){
        super();// calls User's no-arg constructor — sets userId, increments totalUser
        // name/contactInfo stay null since not passed up
        this.borrowedBooksCount = b;
    }

    // constructor taking name + contactInfo
    public Member(String name, String contactInfo){
        super(name, contactInfo);      // calls User's 2-arg constructor — sets userId, name, contactInfo, totalUser
        this.borrowedBooksCount = 0;   // new member starts with 0 borrowed books
    }
}