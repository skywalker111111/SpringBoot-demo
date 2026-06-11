package com.ittao.demo_6_2;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/index")
public class Demo62Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo62Application.class, args);
    }

//    @GetMapping
//    public String index(){
//        return "Get无参请求已实现";
//    }

    @GetMapping("/{id}")
    public String index(@PathVariable long id){
        System.out.println("id:"+id);
        return "Get有参请求已实现";
    }

    @GetMapping
    public String index2(@RequestParam long id,@RequestParam String name){
        System.out.printf("id=%s,name=%s\n",id,name);
        return "Get普通请求传值方法已实现";
    }

    @PostMapping
    public String save(@RequestBody Map<String,String> map){
        System.out.printf(map.toString());
        return "Post请求接收成功";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable long id,@RequestBody Map<String,String> map){
        System.out.printf("id=%s,map=%s\n",id,map.toString());
        return "Put请求接收成功";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable long id){
        System.out.printf("id=%s\n",id);
        return "Delete请求接收成功";
    }
}
