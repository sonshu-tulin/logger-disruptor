package top.xiaoyijun.loggerdisruptor.producer;

import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.EventTranslatorOneArg;
import com.lmax.disruptor.dsl.Disruptor;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import top.xiaoyijun.loggerdisruptor.event.LogEvent;

/**
 * 日志事件生产者：发布日志到Disruptor
 */
@Component
public class LogEventProducer {

    @Resource(name = "eventDisruptor")
    private Disruptor<LogEvent> logEventDisruptor;

    /**
     * 发布事件
     * @param id 消息id
     * @param message 消息内容
     */
    public void publishEvent(long id, String message){
        // 获取 Disruptor 的环形缓冲区
        RingBuffer<LogEvent> ringBuffer = logEventDisruptor.getRingBuffer();

        // 获取可以生成的位置(手动获取可以生成的位置，如果出现异常，该序列号对应事件会被永久占用，环形缓冲区会被耗尽，生产者阻塞)
        long next = ringBuffer.next();
        LogEvent logEvent = ringBuffer.get(next);
        logEvent.setId(id);
        logEvent.setMessage(message);

        // 发布事件
        ringBuffer.publish(next);
    }

    /**
     * 优雅停机
     */
    @PreDestroy
    public void close(){
        logEventDisruptor.shutdown();
    }

}