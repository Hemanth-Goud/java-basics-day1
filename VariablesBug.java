public class VariablesBug {

    public static void main(String[] args) {

        int number = 10;                 // FIX 1: variable declared before use
        double averageMarks = 85.5;      // FIX 2: correct data type for decimal
        boolean isPassed = true;          // FIX 3: boolean keyword lowercase

        number = number + 5;              // FIX 4: variable name corrected

        if (isPassed) {                   // FIX 5: correct condition syntax
            System.out.println("Student Passed");
        }

        System.out.println("Number: " + number);
        System.out.println("Average Marks: " + averageMarks);
    }
}
