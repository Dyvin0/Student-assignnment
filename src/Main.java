public class Main {
    public static void main(String[] args){

        Student student1 = new Student("Ben",20,80);
        Student student2 = new Student("Bona",22,60);

        student1.displayStudentInfo();
        student2.displayStudentInfo();

        System.out.println(student1.calculateGrade());
        System.out.println(student2.calculateGrade());
        System.out.println(student1.isPassed());
        System.out.println(student2.isPassed());
        Student.schoolMotto();
        int bonusMarks= 5;

        student1.marks= student1.marks + bonusMarks;

        System.out.println("updated Marks:" +student1.marks);

        System.out.println(student1.compareMarks(student2));


    }
}
