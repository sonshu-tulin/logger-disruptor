package top.xiaoyijun.loggerdisruptor.handler;

import com.lmax.disruptor.EventHandler;
import org.springframework.stereotype.Component;
import top.xiaoyijun.loggerdisruptor.event.LogEvent;

/**
 * 消费者 1：打印日志消费者实现，需要实现 EventHandler 接口
 */
@Component
public class PrintLogHandler implements EventHandler<LogEvent> {
    @Override
    public void onEvent(LogEvent logEvent, long sequence, boolean b) {
        // 处理事件，打印日志
        System.out.println("[打印日志] ID = " + logEvent.getId() + ", 内容：" + logEvent.getMessage());

        // 模拟处理耗时
        try {
            Thread.sleep(10);
        }catch (Exception e){
            Thread.currentThread().interrupt();
        }
    }
}
