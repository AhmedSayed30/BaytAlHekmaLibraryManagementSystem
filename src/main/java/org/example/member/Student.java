package org.example.member;

public class Student extends Member{
    private int grade;
    public Student(String name, int grade) {
        super(name, 3, MemberTypes.STUDENT);
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}
