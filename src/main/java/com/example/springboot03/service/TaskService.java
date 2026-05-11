package com.example.springboot03.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * @author yanhao
 * @data 2024/9/2
 */
@Service
public class TaskService {

    @Async("taskExecutor")
    public void executeTask(int i) {

        System.out.println("Task " + i + " is running on thread: " + Thread.currentThread().getName());

    }
}
