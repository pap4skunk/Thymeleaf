package com.example.blabla.controller;

import com.example.blabla.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {

//http://localhost:8080/variable-expression
    @GetMapping("variable-expression")
    public String variableExpression(Model model){
        User user = new User("madsengelberthj@gmail.com", "Frs28azu1", "mads973k", "USER");
        model.addAttribute("user", user);
        return "variable-expression";

    }

    //http://localhost:8080/selection-expression
    @GetMapping("selection-expression")
    public String selectionExpression(Model model){
        User user = new User("mads_engelberth@outlook.dk", "Frs28azu1", "pap4skunk", "USER");
        model.addAttribute("user", user);
        return "selection-expression";

    }

    //http://localhost:8080/message-expression
@GetMapping("message-expression")
    public String messageExpression(){
        return "message-expression";

    }

    //http://localhost:8080/link-expression
@GetMapping("link-expression")
    public String linkExpression(Model model){
        model.addAttribute("id", 1);
        return "link-expression";
    }

    //http://localhost:8080/fragment-expression
    @GetMapping("fragment-expression")
    public String fragmentExpression(){
        return "fragment-expression";
    }


    //http://localhost:8080/users
    @GetMapping("/users")
    public String users(Model model){
        User admin = new User("admin@gmail.com", "Frs28azu1", "admin", "ADMIN");
        User pap4skunk = new User("pap4skunk@gmail.com", "Frs28azu1", "pap4skunk", "USER");
        User jonathan = new User("jonathan@gmail.com", "feg34jty1", "jonathan", "USER");
        List<User> users = new ArrayList<>();
        users.add(admin);
        users.add(pap4skunk);
        users.add(jonathan);
        model.addAttribute("users", users);
        return "users";

    }


    //http://localhost:8080/if-unless
@GetMapping("/if-unless")
    public String ifUnless(Model model){
    User admin = new User("admin@gmail.com", "Frs28azu1", "admin", "ADMIN");
    User pap4skunk = new User("pap4skunk@gmail.com", "Frs28azu1", "pap4skunk", "USER");
    User jonathan = new User("jonathan@gmail.com", "feg34jty1", "jonathan", "USER");
    List<User> users = new ArrayList<>();
    users.add(admin);
    users.add(pap4skunk);
    users.add(jonathan);
    model.addAttribute("users", users);
    return "if-unless";
    }


    //http://localhost:8080/switch-case
    @GetMapping("switch-case")
    public String switchCase(Model model){
        User user = new User("lassehansen@gmail.com", "awe56omk", "lassemedhatten", "USER");
        model.addAttribute("user", user);
        return "switch-case";

    }

}
