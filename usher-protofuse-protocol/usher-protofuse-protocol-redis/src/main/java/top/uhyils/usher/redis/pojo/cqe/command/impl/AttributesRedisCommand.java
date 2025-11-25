package top.uhyils.usher.redis.pojo.cqe.command.impl;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.redis.enums.RedisCommandTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.command.AbstractRedisCommand;
import top.uhyils.usher.redis.pojo.cqe.command.SimpleRedisCommand;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月24日 18时20分
 */
public class AttributesRedisCommand extends AbstractRedisCommand {

    private Map<SimpleRedisCommand, SimpleRedisCommand> kv;

    /**
     * 全命令
     */
    private List<SimpleRedisCommand> allCommands;

    public AttributesRedisCommand(List<SimpleRedisCommand> allCommands) {
        this.allCommands = allCommands;
        this.kv = new HashMap<>(allCommands.size() / 2);
        for (int i = 0; i < allCommands.size(); i += 2) {
            SimpleRedisCommand key = allCommands.get(i);
            SimpleRedisCommand value = allCommands.get(i + 1);
            kv.put(key, value);
        }
    }

    /**
     * 获取子命令(如果有的话)
     *
     * @return
     */
    @Override
    public List<SimpleRedisCommand> getCommands() {
        return allCommands;
    }

    /**
     * 命令类型
     *
     * @return
     */
    @Override
    public RedisCommandTypeEnum type() {
        return RedisCommandTypeEnum.ATTRIBUTES;
    }

    /**
     * 值
     *
     * @return
     */
    @Override
    public String value() {
        return UStream.of(allCommands).map(SimpleRedisCommand::value).join(" ");
    }
}
