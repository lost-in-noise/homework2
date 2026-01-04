public class ClassForOverloading {


    void printArray(int[] arrOfNumbers) {
        for (int i = 0; i < arrOfNumbers.length; i++) {
            System.out.println(arrOfNumbers[i]);
        }

    }

    void printArray(String[] arrOfStrings) {
        for (int i = 0; i < arrOfStrings.length; i++) {
            System.out.println(arrOfStrings[i]);
        }
    }


}
