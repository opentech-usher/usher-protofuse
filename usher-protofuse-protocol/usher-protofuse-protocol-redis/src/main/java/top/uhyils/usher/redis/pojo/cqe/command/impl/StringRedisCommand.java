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
public class StringRedisCommand extends AbstractRedisCommand {

    /**
     * 字符串
     */
    private final String str;

    public StringRedisCommand(String str) {
        // 去掉符号位
        this.str = removeMask(str);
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
        return RedisCommandTypeEnum.STRING;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return str;
    }
}
