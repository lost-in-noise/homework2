public class ChildOfAbstractClass extends AbstractClass {
    public String userName;
    String userAddress;
    private int userAge;

    @Override
    void printUserAge() {
        System.out.println("User Age is " + userAge);
    }

    @Override
    void printUserAddress() {
        System.out.println("User Address is " + userAddress);
    }

    public void setUserAge(int userAge) {
        this.userAge = userAge;
    }
}
