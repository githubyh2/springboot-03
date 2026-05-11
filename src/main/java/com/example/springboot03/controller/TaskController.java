package com.example.springboot03.controller;

import com.example.springboot03.service.TaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author yanhao
 * @data 2024/9/2
 */

@Slf4j
@RestController
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/startTasks")
    public String startTasks() {
        for (int i = 0; i < 10; i++) {
            taskService.executeTask(i);
        }
        return "Task started ! ! ";
    }

}
