package com.Jingyao.Javabean;

public class Driver {
    public static void main(String[] args) {

        Student student01 = new Student("Zhang", 90, 80);

        StudentOperator studentOperator = new StudentOperator( student01 );

        studentOperator.PrintTotalScore();
        studentOperator.PrintEachScore();
    }
}
