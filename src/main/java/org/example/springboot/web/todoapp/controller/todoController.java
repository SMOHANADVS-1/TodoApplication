package org.example.springboot.web.todoapp.controller;


import lombok.RequiredArgsConstructor;
import org.example.springboot.web.todoapp.entity.TodoEntity;
import org.example.springboot.web.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class todoController {

    private final TodoRepository todoRepository;

    // Display home page
    @GetMapping({"", "/", "/home"})
    public String showHomePage(Model model) {

        model.addAttribute("todos", todoRepository.findAll());

        return "index";
    }

    // Add new Todo
    @PostMapping("/add")
    public String add(@RequestParam String title) {

        TodoEntity newTodo = new TodoEntity();

        newTodo.setTitle(title);
        newTodo.setCompleted(false);

        todoRepository.save(newTodo);

        return "redirect:/";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id){
        TodoEntity existingTodo = todoRepository.findById(id)
                .orElseThrow(()->new RuntimeException("TODO NOT FOUND: "+id));
      //  existingTodo.setCompleted(true);
        existingTodo.setCompleted(
                !Boolean.TRUE.equals(existingTodo.getCompleted())
        );
        todoRepository.save(existingTodo);
        return "redirect:/";


    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        TodoEntity existingTodo = todoRepository.findById(id)
                .orElseThrow(()->new RuntimeException("TODO NOT FOUND: "+id));
        todoRepository.delete(existingTodo);
        return "redirect:/";
    }
}