package top.uhyils.usher.redis.pojo.cqe.command.impl;


import java.util.Collections;
import java.util.List;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.command.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.SimpleRedisCommand;
import top.uhyils.usher.util.Asserts;
import top.uhyils.usher.util.StringUtil;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时50分
 */
public class BulkStringsRedisCommand extends AbstractRedisCommand {

    private final String value;

    public BulkStringsRedisCommand(String value) {
        String s = removeMask(value);

        Asserts.assertTrue(StringUtil.isDigit(value), "数字中不能存在其他字符:{}", value);
        this.value = value;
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
        return RedisCommandTypeEnum.BULK_STRINGS;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return value.toString();
    }
}
