
package com.example.demo1;


import java.util.HashMap;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

@RestController

@CrossOrigin(origins = "*")
public class Controller {


   // private List<UserModel> admins=new ArrayList<>();
    private Map<String,String> admin=new HashMap<>();


     @PostMapping("/register")
    public String register(@RequestBody UserModel userModel){


        admin.put(userModel.getAdminname(),userModel.getAdminpassword());
        return "Registered successfully";


    }


    @PostMapping("/login")
    public String login(@RequestBody UserModel userModel) {
        //TODO: process POST request

        String adminname=userModel.getAdminname();
        String password=userModel.getAdminpassword();


        if(admin.containsKey(adminname) && admin.get(adminname).equals(password)){
            return "Success";
        }
        
        return "Fail";
    }
    





    
}
