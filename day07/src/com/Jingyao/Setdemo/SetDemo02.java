package com.Jingyao.Setdemo;

import java.util.HashSet;
import java.util.Set;

public class SetDemo02 {
    public static void main(String[] args) {
        //Hashset底层原理
        //HashSet底层是一个哈希表（数组+链表+红黑树）
        //先创建一个初始容量为16，加载因子为0.75的数组
        //HashSet存储元素时，首先会计算元素的哈希值（通过hashCode()方法）
        //然后根据哈希值确定元素在数组中的存储位置（索引）
        //如果该位置没有元素，则直接存储
        //如果该位置有元素（发生哈希冲突），则将新元素添加到该位置的链表或红黑树中
        //在添加元素时，还会调用元素的equals()方法，判断新元素与已有元素是否相等
        //如果相等，则添加失败（不可重复）
        //如果不相等，则添加成功
        //当数组的使用率超过加载因子时（即元素个数超过数组长度的75%），则进行扩容
        //扩容时，会创建一个新的数组，容量为原数组的两倍
        //然后将原数组中的元素重新计算哈希值，存储到新数组中
        //链表长度超过8且数组长度大于64时，链表会转换为红黑树
        //因此，HashSet要求存储的元素必须重写hashCode()和equals()方法，以保证元素的唯一性


        Student s1 = new Student("张三", 20, "北京", "12345678901");
        Student s2 = new Student("李四", 22, "上海", "10987654321");
        Student s3 = new Student("张三", 20, "北京", "12345678901"); //内容与s1相同
        Set<Student> students = new HashSet<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);//s3与s1内容相同，但不是同一个对象
        System.out.println(students);//如果不重写hashCode和equals，s3会被添加成功

    }
}
