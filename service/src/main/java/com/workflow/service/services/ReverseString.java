package com.workflow.service.services;

import ch.qos.logback.core.net.SyslogOutputStream;

public class ReverseString {

    public static void main(String[] args) {

        String str = "Hello";
        StringBuilder dummy = new StringBuilder();

        for(int i = str.length()-1; i >= 0 ; i--){
            dummy.append(str.charAt(i));
        }
        System.out.println(dummy);
    }
}
