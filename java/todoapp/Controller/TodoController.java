package todoapp.Controller;

import todoapp.Entity.TodoEntity;
import todoapp.Repository.TodoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TodoController {

    private final TodoRepository repository;

    public TodoController(TodoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/todoapp")
    public String index(Model model) {
    	System.out.print("こんにちは");
        model.addAttribute("todos", repository.findAll());
        return "index";
    }

    @PostMapping("/todoapp/add")
    public String add(@RequestParam String content) {
        TodoEntity todo = new TodoEntity();
        todo.setContent(content);
        todo.setDone(false);
        repository.save(content);
        return "redirect:/";
    }

    @PostMapping("/done/{id}")
    public String done(@PathVariable Long id) {
        repository.markDone(id);
        return "redirect:/";
    }
}