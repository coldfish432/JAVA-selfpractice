package com.JIngyao.stringdemo;

public class test02 {
    public static void main(String[] args) {

        String code = GetCode(4);
        System.out.println(code);

        System.out.println(GetCode(6));

    }

    public static String GetCode(int n){
        String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        String code="";
        for(int i=0;i<n;i++){
            int index = (int) (Math.random()*str.length());
            code += str.charAt(index);
        }
        return code;
    }

}
