package top.xiaoyijun.loggerdisruptor.config;

import com.lmax.disruptor.YieldingWaitStrategy;
import com.lmax.disruptor.dsl.Disruptor;
import com.lmax.disruptor.dsl.ProducerType;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import top.xiaoyijun.loggerdisruptor.factory.LoggerEventFactory;
import top.xiaoyijun.loggerdisruptor.event.LogEvent;
import top.xiaoyijun.loggerdisruptor.handler.CountLogHandler;
import top.xiaoyijun.loggerdisruptor.handler.PrintLogHandler;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class EventDisruptorConfig {

    @Resource
    private PrintLogHandler printLogHandler;

    @Resource
    private CountLogHandler countLogHandler;

    @Bean("eventDisruptor")
    public Disruptor<LogEvent> messageModelRingBuffer() {
        // 1. 配置参数
        int bufferSize = 1024; // 环形缓冲区大小（必须是2的幂，如1024、2048）
        ExecutorService executor = Executors.newCachedThreadPool(); // 消费者线程池

        //2. 创建Disruptor实例
        Disruptor<LogEvent> disruptor = new Disruptor<>(
                new LoggerEventFactory(), // 事件工厂
                bufferSize,
                executor,
                ProducerType.SINGLE, // 单生产者（多生产者改为MULTI）
                new YieldingWaitStrategy() //等待策略
        );

        // 设置消费者
        disruptor.handleEventsWith(printLogHandler, countLogHandler);

        // 开启 disruptor
        disruptor.start();
        return disruptor;
    }

}
