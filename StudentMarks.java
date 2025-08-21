public class StudentMarks { 

    public static void main(String[] args) {
        int[] marks = {95, 90, 75, 65, 40};
        
        System.out.println("Marks of the Students......");
        
        int total = 0;
        
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i]);
            total += marks[i]; 
        }
        
        double average = (double) total / marks.length;
        
        System.out.println("\nTotal Marks: " + total);
        System.out.println("Average Marks: " + average);
    }
}
