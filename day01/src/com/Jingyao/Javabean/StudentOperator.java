package com.Jingyao.Javabean;

public class StudentOperator {
    private Student student;
    public StudentOperator(Student student) {
        this.student = student;
    }

    public void PrintTotalScore() {
        System.out.println(student.getName() + " total score is " + (student.getChinese()+student.getMath()));
    }

    public void PrintEachScore(){
        System.out.println(student.getName() + " chinese score is " + student.getChinese()
                + " math score is " + student.getMath());
    }
}
