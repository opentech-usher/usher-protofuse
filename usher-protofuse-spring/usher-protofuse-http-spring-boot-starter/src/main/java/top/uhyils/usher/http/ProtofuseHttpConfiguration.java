package top.uhyils.usher.http;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.context.annotation.Bean;
import top.uhyils.usher.http.impl.HttpServiceHandlerImpl;
import top.uhyils.usher.http.netty.HttpNettyServer;
import top.uhyils.usher.http.netty.HttpServiceHandler;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 11时25分
 */
@AutoConfigureAfter(HttpProtofuseHandler.class)
public class ProtofuseHttpConfiguration {

    @Value("${usher.protofuse.http-port:3307}")
    private Integer port;


    @Bean
    public HttpServiceHandler httpServiceHandler(HttpProtofuseHandler httpServiceHandler) {
        return new HttpServiceHandlerImpl(httpServiceHandler);
    }

    @Bean
    public HttpNettyServer mysqlNettyServer(HttpServiceHandler mysqlServiceHandler) throws InterruptedException {
        HttpNettyServer mysqlNettyServer = new HttpNettyServer(mysqlServiceHandler, port);
        mysqlNettyServer.init();
        return mysqlNettyServer;
    }


}
