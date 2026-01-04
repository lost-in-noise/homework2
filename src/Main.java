public class Main {
    public static void main(String[] args) {
//        task 1
        Student studentObj = new Student();
        studentObj.name = "Nancy Kikvadze";
        studentObj.age = 38;
        studentObj.courseName = "Automation";
        studentObj.printInfo();
        studentObj.printStudentInfo();


//        task 2
        Dog dogObj = new Dog();
        dogObj.makeSound();

//        task 3
        int[] arr = {95, 70, 76, 100, 68, 82};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 75) {
                System.out.println(arr[i]);
            }
        }

//        task 4
        ChildOfAbstractClass childObj = new ChildOfAbstractClass();

        childObj.setUserAge(38);
        childObj.userName = "Nancy Kikvadze";
        childObj.userAddress = "Georgia, Tbilisi";
        childObj.printUserName(childObj.userName);
        childObj.printUserAge();
        childObj.printUserAddress();
        childObj.printHelloWorld();

//        task 5
        ChildOfInterFaces childObj2 = new ChildOfInterFaces();
        childObj2.method1();
        childObj2.method2();
        childObj2.method3();


//        task 6
        int[] arrOfNumbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        String[] arrOfStrings = {"a", "b", "c", "d", "e", "f"};
        ClassForOverloading classObj = new ClassForOverloading();
        classObj.printArray(arrOfNumbers);
        classObj.printArray(arrOfStrings);
    }

}