package top.uhyils.usher.http;


import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.lang.Pair;
import com.alibaba.fastjson2.JSONObject;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.uhyils.usher.common.content.ProtofuseContent;
import top.uhyils.usher.common.exception.ProtofuseException;
import top.uhyils.usher.common.pojo.FieldInfo;
import top.uhyils.usher.common.user.ProtofuseSession;
import top.uhyils.usher.node.handler.impl.AbstractNodeHandler;
import top.uhyils.usher.node.pojo.NodeModuleInfo;
import top.uhyils.usher.node.pojo.call.CallNode;
import top.uhyils.usher.plan.exception.SqlParseException;
import top.uhyils.usher.plan.plan.PlanFactory;
import top.uhyils.usher.plan.plan.SqlPlan;
import top.uhyils.usher.plan.pojo.NodeInvokeResult;
import top.uhyils.usher.plan.util.PlanUtil;
import top.uhyils.usher.ustream.UStream;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 11时13分
 */
public abstract class AbstractHttpProtofuseHandler implements HttpProtofuseHandler {

    private Logger logger = LoggerFactory.getLogger(AbstractHttpProtofuseHandler.class.getName());

    /**
     * 默认前缀,默认前缀为 : /protofuse-invoke
     *
     * @return
     */
    @Override
    public String defaultPrefixPath() {
        return "/protofuse-invoke";
    }

    @Override
    public FullHttpResponse buildFailPrefixResponse(FullHttpRequest fullHttpRequest) {

        FullHttpResponse response = new DefaultFullHttpResponse(fullHttpRequest.protocolVersion(), HttpResponseStatus.NOT_FOUND, Unpooled.copiedBuffer("未知的请求路径", StandardCharsets.UTF_8));

        // 设置响应头
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, "text/plain; charset=UTF-8");
        response.headers().set(HttpHeaderNames.CONTENT_LENGTH, response.content().readableBytes());
        return response;
    }

    /**
     * 处理请求
     *
     * @param namespace 请求命名空间
     * @param module    请求模块
     * @param method    请求方法
     * @param headers   请求头
     * @param param     请求入参
     * @param ctx       上下文
     * @param msg       请求
     */
    @Override
    public FullHttpResponse handle(String namespace, String module, HttpMethod method, HttpHeaders headers, JSONObject param, ChannelHandlerContext ctx, FullHttpRequest msg) {
        ProtofuseSession value = new ProtofuseSession();
        value.setNamespace(namespace);
        ProtofuseContent.CALLER_INFO.set(value);

        Map<String, String> headersMap = UStream.of(headers.entries()).toMap(Entry::getKey, Entry::getValue);
        NodeInvokeResult execute;
        try {
            SqlPlan sqlPlan = PlanFactory.buildBlockQuerySelectSqlPlan(namespace, module, headersMap, param);
            execute = PlanUtil.execute(Collections.singletonList(sqlPlan), headersMap, param, command -> {

                CallNode callNode = nodeHandler().makeNode(command);

                Pair<List<FieldInfo>, List<JSONObject>> call = callNode.call(command.getHeader(), command.getParams());
                NodeInvokeResult nodeInvokeResult = new NodeInvokeResult(null);
                nodeInvokeResult.setFieldInfos(call.getKey());
                nodeInvokeResult.setResult(call.getValue());
                return nodeInvokeResult;
            });
        } catch (SqlParseException e) {
            logger.error("[protofuse] http协议,namespace:" + namespace + ", module:" + module + "\n", e);
            throw e;
        }
        // 如果没有结果, 说明不是一个常规的查询语句,返回ok即可,如果报错,则在外部已经进行了try,catch
        if (execute == null || CollectionUtil.isEmpty(execute.getFieldInfos())) {
            return buildSuccessResponse(null, null);
        }
        // 正常返回
        return buildSuccessResponse(execute.getFieldInfos(), execute.getResult());
    }

    public AbstractNodeHandler nodeHandler() {
        return new AbstractNodeHandler() {

            /**
             * 根据数据库和表名获取节点构建信息
             *
             * @param namespace
             * @param module
             *
             * @return
             */
            @Override
            protected NodeModuleInfo findByNamespaceAndModule(String namespace, String module) {
                return AbstractHttpProtofuseHandler.this.findByNamespaceAndModule(namespace, module);
            }
        };
    }

    /**
     * 处理异常
     *
     * @param e
     * @param ctx
     * @param msg
     *
     * @return
     */
    @Override
    public FullHttpResponse handleExceptionResponse(Exception e, ChannelHandlerContext ctx, FullHttpRequest msg) {
        if (e instanceof ProtofuseException) {
            // todo 内部错误
        }
        // 创建错误信息JSON
        JSONObject errorResponse = new JSONObject();
        errorResponse.put("code", 500);
        errorResponse.put("message", e.getMessage());
        errorResponse.put("timestamp", System.currentTimeMillis());

        // 转换为字节
        byte[] contentBytes = errorResponse.toJSONString().getBytes(StandardCharsets.UTF_8);

        // 构建HTTP响应
        FullHttpResponse response = new DefaultFullHttpResponse(
            msg.protocolVersion(),
            HttpResponseStatus.INTERNAL_SERVER_ERROR,
            Unpooled.copiedBuffer(contentBytes)
        );

        // 设置响应头
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, "application/json; charset=UTF-8");
        response.headers().set(HttpHeaderNames.CONTENT_LENGTH, contentBytes.length);

        return response;

    }

    /**
     * 构建成功返回
     *
     * @param fieldInfos 返回字段
     * @param results    返回结果
     *
     * @return
     */
    protected abstract FullHttpResponse buildSuccessResponse(List<FieldInfo> fieldInfos, List<JSONObject> results);

    /**
     * 根据数据库和表名获取节点构建信息
     *
     * @param namespace
     * @param module
     *
     * @return
     */
    protected abstract NodeModuleInfo findByNamespaceAndModule(String namespace, String module);
}
