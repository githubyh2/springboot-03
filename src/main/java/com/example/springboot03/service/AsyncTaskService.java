package com.example.springboot03.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * @author yanhao
 * @data 2024/8/19
 */
@Service
public class AsyncTaskService {
    @Async
    public void executeAsyncTask(Integer i) {
        System.out.println("执行异步任务：" + i + " 线程名称：" + Thread.currentThread().getName());
    }
}
