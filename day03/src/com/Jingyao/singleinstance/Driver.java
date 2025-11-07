package com.Jingyao.singleinstance;

public class Driver {
    public static void main(String[] args) {

        A a1 = A.getInstance();
        A a2 = A.getInstance();

        System.out.println(a1 == a2);
        System.out.println(a1);
        System.out.println(a2);

    }
}
