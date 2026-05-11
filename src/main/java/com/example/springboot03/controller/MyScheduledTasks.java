package com.example.springboot03.controller;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * @author yanhao
 * @data 2024/7/3
 */
@Component
public class MyScheduledTasks {

    // 每隔5秒执行一次
    @Scheduled(fixedRate = 5000)
    public void printMessage() {
        System.out.println("定时任务执行时间：" + new Date());
    }
}
