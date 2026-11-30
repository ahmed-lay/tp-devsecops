package com.example.springboot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

  // private static final String GITHUB_TOKEN = "ghp_1234567890abcdef1234567890abcdef1234";

  @GetMapping("/")
  public String index() {
    return "Bonjour, DevSecOps - Ahmed";
  }

}