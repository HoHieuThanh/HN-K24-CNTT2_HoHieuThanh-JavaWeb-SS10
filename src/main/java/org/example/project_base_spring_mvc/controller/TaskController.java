package org.example.project_base_spring_mvc.controller;

import org.example.project_base_spring_mvc.model.entity.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/home")
public class TaskController {
    private static final List<TaskItem> taskItems = new ArrayList<>();
    static {
        taskItems.add(new TaskItem("T-01", "Cấu hình config", LocalDate.of(2026, 5, 25), "HIGH"));
        taskItems.add(new TaskItem("T-02", "Tạo repository", LocalDate.of(2026, 5, 30), "MEDIUM"));
        taskItems.add(new TaskItem("T-03", "Tạo service", LocalDate.of(2026, 5, 30), "MEDIUM"));
    }
    @GetMapping("/tasks")
    public String taskList(Model model) {
        model.addAttribute("taskItems", taskItems);
        return "task-list";
    }
    @GetMapping("/add-task")
    public String addTask(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }
    @PostMapping("/add-task/ok")
    public String addTask(@ModelAttribute TaskItem taskItem) {
        taskItems.add(taskItem);
        return "redirect:/home/tasks";
    }
}
