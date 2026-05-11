package com.example.springboot03.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * @author yanhao
 * @data 2024/8/16
 */
@Service
public class SpringScheduler {

    private Logger logger = LoggerFactory.getLogger(SpringScheduler.class);

    int count1 = 1;
    int count2 = 1;
    int count3 = 1;

    @Scheduled(fixedRate = 1000)
    @Async
    public void jobFixedRate() {
        Thread.currentThread().setName("间隔执行");
        logger.info("{},执行第{}次", Thread.currentThread().getName(), count1++);
    }

    @Scheduled(fixedRateString = "1000")
    @Async
    public void jobFixedRateString() {
        Thread.currentThread().setName("spel表达式间隔执行");
        logger.info("{},执行第{}次", Thread.currentThread().getName(), count2++);
    }

    @Scheduled(fixedDelay = 3000)
    @Async
    public void jobFixedRateDelay() {
        Thread.currentThread().setName("上次任务完成后间隔执行");
        logger.info("{},执行第{}次", Thread.currentThread().getName(), count3++);

    }


    @Scheduled(initialDelay = 8000, fixedDelay = 1000)
    @Async
    public void jobInitialDelay() {
        Thread.currentThread().setName("spring容器完成后间隔执行");
        logger.info("{},执行第{}次", Thread.currentThread().getName(), count3++);

    }

    // 秒 分 时 日 月 周 年(年可以省略)
    @Scheduled(cron = "0 * 15 * * ?")
    @Async
    public void jobCron() {
        Thread.currentThread().setName("Cron表达式 执行");
        logger.info("{},执行第{}次", Thread.currentThread().getName(), count3++);

    }

}
