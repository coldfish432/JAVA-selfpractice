package com.Jingyao.genericitydemo;

import java.util.ArrayList;

//通配符 & 上下限
public class GenerateDemo05 {
    public static void main(String[] args) {

        ArrayList<xiaomi> xiaomis = new ArrayList<xiaomi>();
        xiaomi.add(new xiaomi());
        xiaomi.add(new xiaomi());
        xiaomi.add(new xiaomi());
        go01(xiaomis);


        ArrayList<BYD> BYDs = new ArrayList<>();
        BYDs.add(new BYD());
        BYDs.add(new BYD());
        go01(BYDs);

        //valueOf将字符串转为对应数据类型(包装类）
        String str01 = "98";
        int num01 = Integer.valueOf(str01);
        System.out.println(num01);

        String str02 = "98.8";
        double num02 = Double.valueOf(str02);
        System.out.println(num02);
    }
    //通配符”？“，可以在使用类型时代表一切类型
    public static void go01(ArrayList<?> cars){

    }
    //泛型上限，接收的必须是Car及其子类
    public static void go02(ArrayList<? extends Car> cars){

    }
    //泛型下限，接收的必须是Car及其父类
    public static void go03(ArrayList<? super Car> cars){

    }


}
