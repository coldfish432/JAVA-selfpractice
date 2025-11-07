package com.Jingyao.exceptiondemo01;
//自定义异常
public class Test03 {

    static void main(String[] args) {

        try {
            setAge(300);
        } catch (JingyaoAgeIllegalExpection e) {
            e.printStackTrace();
        }

    }

    //需求：年龄需要在1 ~ 200 之间，其余抛出异常
    public static int setAge(int age) throws JingyaoAgeIllegalExpection {
        if(age < 1 || age > 200){
            throw new JingyaoAgeIllegalExpection("年龄非法");
        }else{
            return age;
        }
    }
}
