public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Timur", 1, "BDA");
        Student s2 = new Student("Madiyar", 2, "SE");
        Student s3 = new Student("Roman", 3, "CS");
        Student s4 = new Student("Alikhan", 4, "MT");
        Student s5 = new Student("Igor", 5, "DPA");

        s1.updateGPA(3.85);
        s1.addCredits(30);
        s2.updateGPA(3.40);
        s2.addCredits(28);
        s3.updateGPA(3.92);
        s3.addCredits(35);
        s4.updateGPA(3.15);
        s4.addCredits(25);
        s5.updateGPA(3.65);
        s5.addCredits(32);
        Student[] studentsArray = {s1, s2, s3, s4, s5};
        System.out.println("All Students: ");
        for (int i = 0; i < studentsArray.length; i++) {
            System.out.println(studentsArray[i].toString());
        }
        System.out.println("\n=== Array Processing ===");
        System.out.println("Top GPA Student: " + getTopStudent(studentsArray));
        System.out.println("Honors Students Count: " + countHonors(studentsArray));
        System.out.println("Total Credits Earned: " + totalCredits(studentsArray));
        Course oopCourse = new Course("OOP", "Alikhan Orazov", 5);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);
        oopCourse.addStudent(s5, 4);
        System.out.println(oopCourse.toString());
        System.out.println("Highest credit student " + oopCourse.highestCreditStudent());
        System.out.println("Course Average GPA " + oopCourse.courseAverageGPA());
    }

    public static Student getTopStudent(Student arr[]) {
        Student top = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }
        return top;
    }

    public static int countHonors(Student arr[]) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student arr[]) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i].getCredits();
        }
        return sum;
    }
}