package com.example.department.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/department")
public class DeptController {

    @GetMapping("/{id}")
    public String getDepartment(@PathVariable Long id) {
        return "IT Department";
    }
    
    @GetMapping("/feign/{id}")
    public  String  testFeignClient(@PathVariable Long id)
    {
    	System.out.println("IT department "+ id);
    	return "IT department "+ id;
    }
}
