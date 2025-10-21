package top.xiaoyijun.loggerdisruptor.producer;

import com.lmax.disruptor.EventTranslatorOneArg;
import com.lmax.disruptor.RingBuffer;
import com.lmax.disruptor.dsl.Disruptor;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import top.xiaoyijun.loggerdisruptor.event.LogEvent;

/**
 * 日志事件生产者：发布日志到 Disruptor, 使用Translator模式发布事件
 */
@Component
public class LogEventProducer2 {

    @Resource(name = "eventDisruptor")
    private Disruptor<LogEvent> logEventDisruptor;

    /**
     * 事件转换器：封装事件设置逻辑，避免手动操作序列号
     */
    public static final EventTranslatorOneArg<LogEvent, LogData> TRANSLATOR =
            ((logEvent, l, logData) -> {
                logEvent.setId(logData.id);
                logEvent.setMessage(logData.message);
            });

    /**
     * 发布事件
     *
     * @param id      消息id
     * @param message 消息内容
     */
    public void publishEvent(long id, String message) {
        // 获取 Disruptor 的环形缓冲区
        RingBuffer<LogEvent> ringBuffer = logEventDisruptor.getRingBuffer();

        // 发布事件
        ringBuffer.publishEvent(TRANSLATOR, new LogData(id, message));
    }

    // 内部数据载体：封装待发布的参数
    private static class LogData {
        private final long id;
        private final String message;

        public LogData(long id, String message) {
            this.id = id;
            this.message = message;
        }
    }

    /**
     * 优雅停机
     */
    @PreDestroy
    public void close(){
        logEventDisruptor.shutdown();
    }

}