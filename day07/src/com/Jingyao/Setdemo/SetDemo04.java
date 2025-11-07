package com.Jingyao.Setdemo;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo04 {
    //TreeSet集合对于自定义对象的排序
    public static void main(String[] args) {
        /*
        TreeSet集合对于自定义对象的排序
        1.自然排序（实现Comparable接口，重写compareTo方法）
        2.定制排序（Comparator接口，重写compare方法）
         */
        Set<Teacher> teachers = new TreeSet<>(new Comparator<Teacher>() {
            @Override
            public int compare(Teacher o1, Teacher o2) {
                //按照年龄降序排序
                return Double.compare(o1.getSalary(), o2.getSalary());
            }
        });//可以用lambda表达式简化
        //Set<Teacher> teachers = new TreeSet<>((o1, o2) -> Double.compare(o1.getSalary(), o2.getSalary()));
        //再简化
        //Set<Teacher> teachers = new TreeSet<>(Comparator.comparingDouble(Teacher::getSalary));
        teachers.add(new Teacher("Alice", 30, 5000));
        teachers.add(new Teacher("Bob", 25, 6000));
        teachers.add(new Teacher("Charlie", 35, 5500));
        //System.out.println(teachers);//ClassCastException,因为Teacher没有实现Comparable接口,无法比较大小
        for (Teacher teacher : teachers) {
            System.out.println(teacher);
        }

    }

}
