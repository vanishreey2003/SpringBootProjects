package com.example.springproject1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/one")// for entire class the url mapping
public class one {
    @RequestMapping("/vsy")
    public String java()
    {
        return "hello springboot";
    }
    @RequestMapping("/vs")
    public String java1()
    {
        return "hello spring";
    }
}
