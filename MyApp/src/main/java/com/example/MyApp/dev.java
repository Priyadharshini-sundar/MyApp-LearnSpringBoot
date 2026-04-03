package com.example.MyApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class dev {

    //field injection
    @Autowired
    @Qualifier("laptop")
    private computer comp;

      //Constructor injection
//    public dev(laptop lap){
//        this.lap = lap;
//    }
//
      //setter injection
//    @Autowired
//    public void setLap(laptop lap){
//        this.lap = lap;
//    }

    public void build(){
        comp.compile();
        System.out.println("Working on awesome project");
    }
}
