package top.xiaoyijun.loggerdisruptor.handler;

import com.lmax.disruptor.EventHandler;
import org.springframework.stereotype.Component;
import top.xiaoyijun.loggerdisruptor.event.LogEvent;

import java.util.concurrent.atomic.AtomicLong;

/**
 * 消费者2：统计日志总数
 */
@Component
public class CountLogHandler implements EventHandler<LogEvent> {
    private final AtomicLong count = new AtomicLong(0); // 原子类保证线程安全

    @Override
    public void onEvent(LogEvent event, long sequence, boolean endOfBatch) {
        // 累加计数
        count.incrementAndGet();
        
        // 若到达最后一批事件，输出统计结果
        if (endOfBatch) {
            System.out.println("\n[统计结果] 总日志数：" + count.get());
        }
    }
}