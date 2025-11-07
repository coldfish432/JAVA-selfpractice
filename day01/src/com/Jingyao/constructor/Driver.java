package com.Jingyao.constructor;

public class Driver {

    public static void main(String[] args) {

        Student student01 = new Student();
        Student student02 = new Student(18,"zhang");
        Student student03 = new Student();
        student03.setAge(17);
        System.out.println(student01);
        System.out.println(student02);
        System.out.println(student03.getAge());

    }
}
