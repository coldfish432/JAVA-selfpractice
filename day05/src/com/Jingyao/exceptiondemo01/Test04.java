package com.Jingyao.exceptiondemo01;

public class Test04 {
    public static void main(String[] args) {
        setAge(300);//编译时不报异常
    }

    public static int setAge(int age) throws JingyaoAgeIllegalRuntimeExpection {
        if(age < 1 || age > 200){
            throw new JingyaoAgeIllegalRuntimeExpection("年龄非法");
        }else{
            return age;
        }
    }
}
