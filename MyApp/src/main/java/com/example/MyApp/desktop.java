package com.example.MyApp;

import org.springframework.stereotype.Component;

@Component
public class desktop implements computer {
    public void compile(){
        System.out.println("Compiling with 404 bugs");
    }
}
