package com.example.demo.Controller;

import com.example.demo.Entity.Todo;
import com.example.demo.Entity.User;
import com.example.demo.Repository.TodoRepo;
import com.example.demo.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/account")
public class TodoController {

    @Autowired
    private TodoRepo todoRepo;

    @Autowired
    private UserRepo userRepo;

    @GetMapping
    public String accountPage(Model model, Principal principal) {
        model.addAttribute("todos", todoRepo.findByUserUsername(principal.getName()));
        model.addAttribute("newTodo", new Todo());
        return "account"; // account.html
    }

    @PostMapping("/add")
    public String addTodo(@ModelAttribute Todo todo, Principal principal) {
        User user = userRepo.findByUsername(principal.getName()).orElseThrow();
        todo.setUser(user);
        todoRepo.save(todo);
        return "redirect:/account";
    }
}
