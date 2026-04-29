package com.example.blabla.controller;

import com.example.blabla.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

//http://localhost:8080/variable-expression
    @GetMapping("variable-expression")
    public String variableExpression(Model model){
        User user = new User("madsengelberthj@gmail.com", "Frs28azu1", "mads973k");
        model.addAttribute("user", user);
        return "variable-expression";

    }

    //http://localhost:8080/selection-expression
    @GetMapping("selection-expression")
    public String selectionExpression(Model model){
        User user = new User("mads_engelberth@outlook.dk", "Frs28azu1", "pap4skunk");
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
}
