package top.uhyils.usher.node;


import cn.hutool.core.lang.Pair;
import cn.hutool.extra.spring.SpringUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.pojo.SqlInvokeCommand;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.node.pojo.call.AbstractLeafCallNode;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年11月03日 15时21分
 */
public class BeanMethodCallNode extends AbstractLeafCallNode {


    public BeanMethodCallNode(SqlInvokeCommand myInvokeCommand, NodeModuleInfo nodeModuleInfo) {
        super(myInvokeCommand, nodeModuleInfo);
    }

    /**
     * 节点执行
     *
     * @param header 请求头,按需使用
     * @param params 请求体
     */
    @Override
    public Pair<List<FieldInfo>, List<JSONObject>> call(Map<String, String> header, JSONObject params) {
        // 获取bean
        Object bean = SpringUtil.findSpringBean(header, params);
        // 获取方法
        Method method = findInvokeMethod(bean, header, params);
        try {
            String jsonString = JSON.toJSONString(method.invoke(bean));
            return dealStrResult(jsonString);
        } catch (IllegalAccessException e) {
            LogUtil.error(e);
            // 报错问题解决
        } catch (InvocationTargetException e) {
            LogUtil.error(this, e);
            // 报错问题解决
        }
        return null;
    }

}
