package org.example.session10.controller;

import jakarta.validation.Valid;
import org.example.session10.model.Priority;
import org.example.session10.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Controller
@RequestMapping
public class TaskController {
    List<TaskItem> taskItemList = new ArrayList<>(
            Arrays.asList(
                    new TaskItem("T01", "Lau nhà",  LocalDate.of(2026, 4, 18), Priority.HIGH),
                    new TaskItem("T02", "Giặt quần áo", LocalDate.of(2026, 4, 24), Priority.LOW),
                    new TaskItem("T03", "Quét sân",  LocalDate.of(2026, 4, 21), Priority.MEDIUM),
                    new TaskItem("T04", "Nấu cơm",  LocalDate.of(2026, 4, 20), Priority.MEDIUM),
                    new TaskItem("T05", "Học bài",  LocalDate.of(2026, 4, 19), Priority.HIGH)
            )
    );

    @GetMapping("/task-list")
    public String list(Model model) {
        model.addAttribute("tasks", taskItemList);
        return "task-list";
    }

    @GetMapping
    public String taskForm(Model model){
        model.addAttribute("task", new TaskItem());
        return "task-form";
    }

    @PostMapping("/add")
    public String addTask(
            @Valid @ModelAttribute("tasks") TaskItem taskItem,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            return "task-form";
        }
        taskItemList.add(taskItem);
        return "redirect:/task-list";
    }

}

