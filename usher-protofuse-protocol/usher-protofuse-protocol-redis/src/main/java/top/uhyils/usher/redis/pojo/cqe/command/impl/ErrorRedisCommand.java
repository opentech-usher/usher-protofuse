package top.uhyils.usher.redis.pojo.cqe.command.impl;


import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.command.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.SimpleRedisCommand;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时18分
 */
public class ErrorRedisCommand extends AbstractRedisCommand {

    /**
     * 错误类型
     */
    private final String errorTypeStr;

    /**
     * 错误信息字符串
     */
    private final String str;

    public ErrorRedisCommand(String value) {
        String s = removeMask(value);
        int firstSpace = s.indexOf(" ");
        this.errorTypeStr = value.substring(0, firstSpace);
        this.str = value.substring(firstSpace + 1);
    }

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    @Override
    public List<SimpleRedisCommand> getCommands() {
        return Collections.emptyList();
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.ERROR;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return errorTypeStr + " " + str;
    }
}
