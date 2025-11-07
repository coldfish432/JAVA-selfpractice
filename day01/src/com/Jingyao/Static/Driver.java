package com.Jingyao.Static;

public class Driver {
    public static void main(String[] args) {

        //name属于Student类，可以并且建议之间“.”出来
        Student.name = "Zhao";

        //不推荐
        Student student01 = new Student();
        student01.name = "Qian";

        //不推荐
        Student student02 = new Student();
        student02.name = "Sun";

        System.out.println(Student.name);//Sun
        System.out.println(student01.name);//Sun
        System.out.println(student02.name);//Sun，由于static所以只存在一个name，Sun覆盖之前name

        //age属于每个student对象，可以有多个
        student01.age = 10;
        student02.age = 20;
        System.out.println(student01.age);//10
        System.out.println(student02.age);//20

        new User();
        new User();
        System.out.println(User.number);//2 ,因为创建了两个User实例
    }
}
