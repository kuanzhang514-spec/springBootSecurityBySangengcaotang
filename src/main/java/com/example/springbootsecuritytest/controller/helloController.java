package com.example.springbootsecuritytest.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
@Slf4j
public class helloController {

    @GetMapping
    @PreAuthorize("hasAnyAuthority('system:test:list')")
    public String helloSpringBoot() {
        log.info("hello的controller 正在执行......");
        return "Hello Spring Boot";
    }
}
