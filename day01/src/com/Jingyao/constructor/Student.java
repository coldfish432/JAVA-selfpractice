package com.Jingyao.constructor;

public class Student {
    private int age;
    private String name;
    //无参构造器，类中本身存在
    public Student() {}
    //有参构造器，只要存在有参构造器，如需使用无参构造器就需要重写
    public Student(int age, String name) {
        //this用来拿当前对象方法
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }
}
