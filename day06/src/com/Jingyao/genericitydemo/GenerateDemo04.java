package com.Jingyao.genericitydemo;
//泛型方法
public class GenerateDemo04 {
    public static void main(String[] args) {
        String[] names = {"a", "b", "c"};
        printArray(names);

        Teacher[] teachers = new Teacher[3];
        printArray(teachers);

        Teacher tea = get(teachers);
        System.out.println(tea);
        String str = get(names);
        System.out.println(str);


    }

    public static <T> void printArray(T[] names){
        for (T name : names){
            System.out.println(name);
        }
    }

    public static <T> T get(T[] names){
        return null;
    }
}
