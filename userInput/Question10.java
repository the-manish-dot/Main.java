public class StudentMarks {
    public static void main(String[] args) {

        int sub1 = 80;
        int sub2 = 75;
        int sub3 = 90;
        int sub4 = 85;
        int sub5 = 70;

        int total = sub1 + sub2 + sub3 + sub4 + sub5;

        double average = total / 5.0;

        double percentage = (total / 500.0) * 100;

        System.out.println("Marks in Subject 1: " + sub1);
        System.out.println("Marks in Subject 2: " + sub2);
        System.out.println("Marks in Subject 3: " + sub3);
        System.out.println("Marks in Subject 4: " + sub4);
        System.out.println("Marks in Subject 5: " + sub5);

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Percentage: " + percentage + "%");
    }
}