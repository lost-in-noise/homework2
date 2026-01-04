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


    }

}