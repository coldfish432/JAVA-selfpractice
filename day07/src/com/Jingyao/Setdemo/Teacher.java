package com.Jingyao.Setdemo;

public class Teacher implements Comparable<Teacher> {
    private String name;
    private int age;
    private double salary;

    public Teacher(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }

    //左边大于右边返回正数
    //左边等于右边返回0
    //左边小于右边返回负数
    @Override
    public int compareTo(Teacher o) {
        //按照年龄升序排序
        return this.getAge() - o.getAge();
    }
}
