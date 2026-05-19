public class Student {

    String name;
    int age;
    int marks;

    public Student(String name, int age, int marks){

        this.name = name;
        this.age = age;
        this.marks = marks;

    }

    public void displayStudentInfo(){

        System.out.println("Name:" + name);
        System.out.println("Age:" + age);
        System.out.println("Marks:" + marks);

    }

    public String calculateGrade(){
        if(marks >= 80){
            return "A";

        }
        else if (marks >= 70) {
            return "B";

        }
        else if (marks >= 60) {
            return "C";

        } else if (marks >= 50) {
            return "D";

            }

        else {
            return "F";
        }

    }

    public boolean isPassed(){
        return marks >= 50;
    }

    public static void schoolMotto(){
        System.out.println("Education For Everyone");
    }

    public String compareMarks(Student otherStudent){

        if(this.marks > otherStudent.marks){

            return this.name;
        }

        else {
            return otherStudent.name;
        }
    }


}
