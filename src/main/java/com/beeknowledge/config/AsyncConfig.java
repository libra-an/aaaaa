package com.beeknowledge.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class AsyncConfig {

    // Cấu hình ThreadPool cho xử lý bất đồng bộ (@Async)
    @Bean(name = "taskExecutor")
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(2);               // Số thread tối thiểu
        executor.setMaxPoolSize(5);                // Số thread tối đa
        executor.setQueueCapacity(100);            // Số task trong hàng đợi
        executor.setThreadNamePrefix("Async-");    // Tên prefix thread
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(60);   // Timeout khi shutdown
        executor.initialize();
        return executor;
    }
}
