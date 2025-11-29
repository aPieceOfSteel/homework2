package com.example.springBucks.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AutowireBeanService {

    @Autowired
    private AutowireBean autowireBean;
}
