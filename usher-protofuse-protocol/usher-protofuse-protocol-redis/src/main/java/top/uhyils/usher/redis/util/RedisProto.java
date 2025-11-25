/*
 * Copyright (C) 2015 Baidu, Inc. All Rights Reserved.
 */
package top.uhyils.usher.redis.util;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.enums.RedisRespTypeEnum;
import top.uhyils.usher.redis.pojo.cqe.resp.SimpleRedisResp;
import top.uhyils.usher.util.Pair;

/**
 * 协议解析工具
 * 根据mysql协议解析工具转换而来
 * 参考: https://gitee.com/337163833/avalon.git
 */
public class RedisProto {

    private static final Logger logger = LoggerFactory.getLogger(RedisProto.class);

    /**
     * 内容
     */
    public byte[] packet = null;

    /**
     * 偏移
     */
    public int offset = 0;


    public RedisProto(byte[] packet) {
        this.packet = packet;
    }

    public RedisProto(byte[] packet, int offset) {
        this.packet = packet;
        this.offset = offset;
    }


    public boolean has_remaining_data() {
        return this.packet.length - this.offset > 0;
    }


    public byte[] get_fixed_byte(int length) {
        int start = offset;
        byte[] result = new byte[length];
        System.arraycopy(packet, start, result, length, length);
        offset += length + 2;
        return result;
    }


    public long get_int() {
        byte[] toDelimiter = get_to_delimiter();
        if (toDelimiter != null) {
            return Long.parseLong(new String(toDelimiter));
        }
        return 0;
    }

    public List<SimpleRedisResp> get_array(long length) {
        List<SimpleRedisResp> result = new ArrayList<>();
        for (long i = 0; i < length; i++) {
            result.add(get_one());
        }
        return result;
    }

    public byte[] get_string() {
        return get_to_delimiter();
    }

    /**
     * 获取数据直到下一个分隔符
     *
     * @return
     */
    public byte[] get_to_delimiter() {
        int start = offset;
        for (int i = start; i < this.packet.length; i++) {
            if (this.packet[i] == RedisContent.FIRST_DELIMITER || this.packet[i + 1] == RedisContent.SECOND_DELIMITER) {
                byte[] result = new byte[i - start];
                System.arraycopy(packet, offset, result, 0, i - start);
                offset = i + 2;
                return result;
            }
        }
        return null;
    }

    /**
     * 根据首个获取到的长度直接获取值
     *
     * @return
     */
    public List<SimpleRedisResp> get_array_by_first_length() {
        long length = get_int();
        return get_array(length);
    }

    /**
     * 根据首个获取到的长度直接获取值
     *
     * @return
     */
    public byte[] get_byte_by_first_length() {
        long length = get_int();
        return get_fixed_byte((int) length);
    }

    public int getOffset() {
        return this.offset;
    }


    public SimpleRedisResp get_one() {
        int start = this.offset;
        byte type = this.packet[start];
        RedisRespTypeEnum byCode = RedisRespTypeEnum.findByCode((char) type);
        if (byCode == null) {
            throw new ProtofuseException("协议解析失败:{}" + new String(this.packet));
        }

        Pair<SimpleRedisResp, Integer> parse = byCode.parse(this.packet, this.offset + 1);
        this.offset = parse.getValue();
        return parse.getKey();
    }

    public List<SimpleRedisResp> get_array_to_end() {
        List<SimpleRedisResp> commands = new ArrayList<>();
        while (has_remaining_data()) {
            commands.add(get_one());
        }
        return commands;
    }
}
