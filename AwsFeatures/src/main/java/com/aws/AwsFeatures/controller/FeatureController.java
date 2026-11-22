package com.aws.AwsFeatures.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FeatureController {

    @GetMapping("/hello")
    public String hello() {

        return "Hello world";
    }
}
