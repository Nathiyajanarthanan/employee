package com.example.springsecurity;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hellocontroller {
    @GetMapping("/")
    public String hello(){
        return "Hello World";
    }
    @GetMapping("/session")
    public String session(HttpServletRequest request) {
        return request.getSession().getId();
    }RTT
    @GetMapping("/home")
    public CsrfToken home(HttpServletRequest request){
       // return "Spring Hello World" + request.getSession().getId();
        return (CsrfToken) request.getAttribute("_csrf");
    }
    @PostMapping("/about")
    public String about(){
        return "hi about";
    }
}
