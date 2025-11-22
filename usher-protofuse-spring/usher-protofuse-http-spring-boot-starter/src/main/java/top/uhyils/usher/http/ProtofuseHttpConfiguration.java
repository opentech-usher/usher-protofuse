package top.uhyils.usher.http;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.context.annotation.Bean;
import top.uhyils.usher.http.netty.HttpNettyServer;
import top.uhyils.usher.http.netty.HttpProtocolHandler;
import top.uhyils.usher.http.netty.HttpProtocolHandlerImpl;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 11时25分
 */
@AutoConfigureAfter(HttpProtofuseHandler.class)
public class ProtofuseHttpConfiguration {

    @Value("${usher.protofuse.http-port:7950}")
    private Integer port;


    @Bean
    public HttpProtocolHandler httpServiceHandler(HttpProtofuseHandler httpServiceHandler) {
        return new HttpProtocolHandlerImpl(httpServiceHandler);
    }

    @Bean
    public HttpNettyServer mysqlNettyServer(HttpProtocolHandler mysqlServiceHandler) throws InterruptedException {
        HttpNettyServer mysqlNettyServer = new HttpNettyServer(mysqlServiceHandler, port);
        mysqlNettyServer.init();
        return mysqlNettyServer;
    }


}
