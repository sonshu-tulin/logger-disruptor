package top.xiaoyijun.loggerdisruptor.event;

import lombok.Data;

/**
 * 日志事件
 */
@Data
public class LogEvent {
    private long id;       // 日志ID
    private String message; // 日志内容
}
