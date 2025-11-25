package top.uhyils.usher.redis.pojo.response.impl;

import cn.hutool.core.map.MapUtil;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.redis.content.RedisContent;
import top.uhyils.usher.redis.pojo.response.AbstractRedisResponse;
import top.uhyils.usher.redis.util.RedisUtil;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年11月03日 20时39分
 */
public class ResultSetResponse extends AbstractRedisResponse {

    /**
     * 列类型
     */
    private final List<FieldInfo> fields;

    /**
     * 要返回的信息
     */
    private final List<JSONObject> jsonInfo;

    /**
     * 数据库状态
     */
    private final RedisServerStatusEnum serverStatus;

    /**
     * 告警计数
     */
    private final int warnCount;

    public ResultSetResponse(List<FieldInfo> fields, List<JSONObject> jsonInfo, RedisServerStatusEnum serverStatus) {
        this(fields, jsonInfo, serverStatus, RedisContent.REDIS_TCP_INFO.get().warnCount());
    }

    public ResultSetResponse(List<FieldInfo> fields, List<JSONObject> jsonInfo, RedisServerStatusEnum serverStatus, int warnCount) {
        super();
        this.fields = fields;
        this.jsonInfo = jsonInfo;
        this.serverStatus = serverStatus;
        this.warnCount = warnCount;
    }

    public ResultSetResponse(List<FieldInfo> fields, List<JSONObject> jsonInfo) {
        this(fields, jsonInfo, RedisServerStatusEnum.SERVER_STATUS_NO_BACKSLASH_ESCAPES, RedisContent.REDIS_TCP_INFO.get().warnCount());
    }

    @Override
    public byte getFirstByte() {
        return (byte) 0xFF;
    }

    @Override
    public String toResponseStr() {
        StringBuilder sb = new StringBuilder("返回表格:\n");
        for (FieldInfo field : fields) {
            sb.append("|");
            sb.append(field.getFieldName());
            sb.append("\t");
        }
        sb.append("\n");
        for (Object entry : jsonInfo) {
            JSONObject jsonEntity = (JSONObject) entry;
            for (FieldInfo field : fields) {
                Object o = jsonEntity.get(field.getFieldName());
                sb.append("|");
                if (o != null) {
                    sb.append(o);
                }
                sb.append("\t");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override
    public List<byte[]> toByteNoMarkIndex() {
        List<byte[]> results = new ArrayList<>(5);
        List<byte[]> fields = toFields();
        byte[] eof = toEof();
        List<byte[]> rowDatas = toRowData();
        // todo 这里不正确, 正确的resultSet应该返回多个数组, 1.col条数 2.col信息们 3.eof 4.result们 5.ok
        /*1.col条数*/
        results.add(makeColSizeByteArray(fields.size()));
        /*2.col信息*/
        results.addAll(fields);
        /*3.eof*/
        //        results.add(eof);
        /*4.result*/
        results.addAll(rowDatas);
        /*5.ok*/
        results.addAll(new OkResponse(SqlTypeEnum.QUERY, Boolean.FALSE).toByteNoMarkIndex());
        return results;
    }


    /**
     * 获取列信息
     *
     * @return
     */
    private List<byte[]> toFields() {
        List<byte[]> results = new ArrayList<>(jsonInfo.size());
        for (FieldInfo field : fields) {
            byte[] bytes = RedisUtil.toFieldBytes(field);
            results.add(bytes);
        }
        return results;
    }

    /**
     * eof
     *
     * @return
     */
    private byte[] toEof() {
        List<byte[]> results = new ArrayList<>(3);
        results.add(new byte[]{(byte) 0xfe});
        results.add(RedisUtil.buildFixedInt(2, warnCount));
        results.add(RedisUtil.buildFixedInt(2, serverStatus.getCode()));
        return RedisUtil.mergeListBytes(results);
    }

    /**
     * 转换为row数据
     *
     * @return
     */
    private List<byte[]> toRowData() {
        List<byte[]> results = new ArrayList<>();

        for (int i = 0; i < jsonInfo.size(); i++) {
            Map<String, Object> jsonObject = jsonInfo.get(i);
            if (MapUtil.isEmpty(jsonObject)) {
                continue;
            }
            List<byte[]> row = new ArrayList<>();
            for (FieldInfo field : fields) {
                String fieldName = field.getFieldName();
                Object o = jsonObject.get(fieldName);
                byte[] byteData = transObjToByte(o);
                row.add(byteData);
            }
            results.add(RedisUtil.mergeListBytes(row));
        }
        return results;
    }

    /**
     * resultSet返回中的长度
     *
     * @param size
     *
     * @return
     */
    private byte[] makeColSizeByteArray(int size) {
        return RedisUtil.toBytes(size);
    }

    /**
     * 转换obj为data
     *
     * @param obj
     *
     * @return
     */
    private byte[] transObjToByte(Object obj) {
        if (obj == null) {
            return new byte[]{(byte) 0xfb};
        }
        if (obj instanceof Date) {
            Date dateValue = (Date) obj;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            return RedisUtil.mergeLengthCodedBinary(simpleDateFormat.format(dateValue));
        }
        if (obj instanceof String) {
            return RedisUtil.mergeLengthCodedBinary((String) obj);
        }
        if (obj instanceof Long) {
            return RedisUtil.varString(Long.toString((Long) obj));
        }
        if (obj instanceof Double) {
            return RedisUtil.varString(Double.toString((double) obj));
        }
        if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            return RedisUtil.varString(bigDecimal.toString());
        }
        if (obj instanceof Integer) {
            return RedisUtil.varString(Integer.toString((int) obj));
        }
        if (obj instanceof Boolean) {
            return RedisUtil.varString(Integer.toString((Boolean) obj ? 1 : 0));
        }
        if (obj instanceof JSONArray) {
            return RedisUtil.mergeLengthCodedBinary(obj.toString());
        }
        throw new ProtofuseException("redis 数据暂未支持类型:" + obj.getClass().getName());
    }

}
