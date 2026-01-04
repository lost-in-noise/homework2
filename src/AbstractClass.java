public abstract class AbstractClass {
    void printHelloWorld() {
        System.out.println("Hello World");
    }

    void printUserName(String name) {
        System.out.println("User Name : " + name);
    }

    abstract void printUserAge();

    abstract void printUserAddress();
}
