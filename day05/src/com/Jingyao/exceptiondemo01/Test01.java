package com.Jingyao.exceptiondemo01;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Test01 {

    public static void main(String[] args) {

        //show01();
        try {
            //监视代码，出现异常会被catch拦截
            show02();
        } catch (ParseException e) {
            e.printStackTrace();//打印异常信息
        }

    }
    //运行时异常: 编译阶段不报错，运行后报错
    public static void show01(){
        int[] arr = {1, 2 ,3};
        System.out.println(arr[3]);//ArrayIndexOutOfBoundsException

        //空指针异常（常见）
        String str = null;
        System.out.println(str.length());//NullPointerException
    }

    //编译时异常
    public static void show02() throws ParseException {//alt + enter +enter抛出异常
        String str = "11/04/2025 07:45:33";
        //把字符串解析成JAVA的一个时间对象
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date date = null;//编译时异常，提醒该代码容易写错
            date = sdf.parse(str);

        System.out.println(date);
    }
}
