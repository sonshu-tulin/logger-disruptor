package top.xiaoyijun.loggerdisruptor;


import jakarta.annotation.Resource;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import top.xiaoyijun.loggerdisruptor.producer.LogEventProducer;
import top.xiaoyijun.loggerdisruptor.producer.LogEventProducer2;

@Component
public class EventPublishTest implements CommandLineRunner {
    // 注入生产者
    @Resource
    private LogEventProducer logEventProducer;

    @Resource
    private LogEventProducer2 logEventProducer2;

    @Override
    public void run(String... args) throws Exception {
        // 模拟发布10条日志
        for (int i = 1; i <= 10; i++) {
            //logEventProducer.publishEvent(i, "这是第" + i + "条日志");
            logEventProducer2.publishEvent(i, "这是第" + i + "条日志");
            // 间隔50ms
            Thread.sleep(50);
        }
    }

}
