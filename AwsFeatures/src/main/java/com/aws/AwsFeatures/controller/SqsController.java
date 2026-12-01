package com.aws.AwsFeatures.controller;

import com.aws.AwsFeatures.entity.Product;
import com.aws.AwsFeatures.service.ProductService;
import com.aws.AwsFeatures.service.SqsProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
    @RequestMapping("/sqs/push")
@RequiredArgsConstructor
public class SqsController {

    @Autowired
    private final SqsProducer service;

    @GetMapping("/{msg}")
    public String getProduct(@PathVariable String msg) {
          service.sendMessage(msg);
          return "Pushed to Queue = " + msg;
    }

}
