package com.example.MyApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class laptop implements computer {
    public void compile(){
        System.out.println("Compiling with 404 bugs");
    }
}
