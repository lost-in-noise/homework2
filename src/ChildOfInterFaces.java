public class ChildOfInterFaces implements Interface1, Interface2, Interface3 {

    @Override
    public void method1() {
        System.out.println("ეს არის პირველი ინტერფეისის მეთოდის ოვერრაიდი");
    }

    @Override
    public void method2() {
        System.out.println("ეს არის მეორე ინტერფეისის მეთოდის ოვერრაიდი");
    }

    @Override
    public void method3() {
        System.out.println("ეს არის მესამე ინტერფეისის მეთოდის ოვერრაიდი");
    }
}
