package org.example.project_base_spring_mvc.controller;

import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.ArrayList;
import java.util.List;


@Controller
@EnableWebMvc
@ComponentScan(basePackages = "org.example.project_base_spring_mvc")
public class TaskController {
    // khởi tạo một List<TaskItem> để lưu một danh sách chứa công việc mẫu



private final List<TaskItem> taskList = new ArrayList<>();

public TaskController() {
    // Thêm một số công việc mẫu vào danh sách
    taskList.add(new TaskItem("1", "Hoàn thành báo cáo", null, "Cao"));
    taskList.add(new TaskItem("2", "Gọi điện cho khách hàng", null, "Trung bình"));
    taskList.add(new TaskItem("3", "Lên kế hoạch dự án mới", null, "Thấp"));
}

        // phương thức getAllTasks() trả về danh sách tất cả công việc
    public List<TaskItem> getAllTasks() {
        return taskList;
    }

   @GetMapping ("/tasks")
    public String showTasks(Model model) {
        model.addAttribute("tasks", getAllTasks());
        return "task-list";
    }

     @GetMapping("/tasks/new")
    public String showCreateForm(Model model) {
        model.addAttribute("task", new TaskItem());
        return "task-form";
    }
    // sau khi thêm thì điều hướng về trang danh sách công việc





     @GetMapping("/tasks/create")
    public String createTask(@ModelAttribute TaskItem task) {
        taskList.add(task);
        return "redirect:/tasks";
    }

}
