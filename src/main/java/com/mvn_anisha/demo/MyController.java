package com.mvn_anisha.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    public class anisha;

    @GetMapping("/")
    public String home() {
        return """
                Student Details:

                Name        : Anisha A
                Year        : IV
                Department  : CSE
                DOB         : 06-11-2005
                College     : LICET
                """;
    }
}
