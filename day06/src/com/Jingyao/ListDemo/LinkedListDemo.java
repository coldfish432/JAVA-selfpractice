package com.Jingyao.ListDemo;

import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {
    public static void main(String[] args) {
        //LinkedList底层原理
        //LinkedList底层是一个双向链表
        //每个元素称为一个节点，每个节点包含三个部分：数据域、前驱指针、后继指针
        //前驱指针指向前一个节点，后继指针指向后一个节点
        //优点：增删速度快，只需要修改前驱和后继指针即可，时间复杂度为O(1)
        //缺点：查询速度慢，需要从头节点或尾节点开始遍历，时间复杂度为O(n)
        //因此，LinkedList适合频繁增删元素的场景，而不适合频繁查询元素的场景
        //LinkedList添加了很多首尾操作的方法

        //设计队列
        LinkedList<String> queue = new LinkedList<>();
        //入列
        queue.addLast("java");
        queue.addLast("python");
        System.out.println(queue);
        //出列
        queue.removeFirst();
        System.out.println(queue);

        //设计栈
        LinkedList<String> stack = new LinkedList<>();
        //入栈
        stack.addFirst("第一颗子弹");
        stack.addFirst("第二颗子弹");
        stack.push("第三颗子弹");//等同于addFirst
        System.out.println(stack);
        //出栈
        stack.removeFirst();
        stack.pop();//等同于removeFirst
        System.out.println(stack);
    }
}
