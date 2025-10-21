package top.xiaoyijun.loggerdisruptor.factory;

import com.lmax.disruptor.EventFactory;
import top.xiaoyijun.loggerdisruptor.event.LogEvent;

/**
 * 日志事件工厂：负责创建日志事件实例，需要实现 EventFactory 接口
 */
public class LoggerEventFactory implements EventFactory<LogEvent> {
    @Override
    public LogEvent newInstance() {
        // 预创建事件（Disruptor 会预先分配缓冲区大小的事件）
        return new LogEvent();
    }
}
