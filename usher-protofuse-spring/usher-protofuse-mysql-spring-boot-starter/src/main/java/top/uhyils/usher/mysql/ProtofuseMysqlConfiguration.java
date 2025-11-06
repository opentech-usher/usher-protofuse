package top.uhyils.usher.mysql;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.context.annotation.Bean;
import top.uhyils.usher.mysql.impl.MysqlServiceHandlerImpl;
import top.uhyils.usher.mysql.netty.MysqlNettyServer;

/**
 * @author uhyils <247452312@qq.com>
 * @date 文件创建日期 2025年10月18日 11时25分
 */
@AutoConfigureAfter(MysqlProtofuseHandler.class)
public class ProtofuseMysqlConfiguration {

    @Value("${usher.protofuse.mysql-port:7951}")
    private Integer port;


    @Bean
    public MysqlServiceHandler mysqlServiceHandler(MysqlProtofuseHandler mysqlProtofuseHandler) {
        return new MysqlServiceHandlerImpl(mysqlProtofuseHandler);
    }

    @Bean
    public MysqlNettyServer mysqlNettyServer(MysqlServiceHandler mysqlServiceHandler) throws InterruptedException {
        MysqlNettyServer mysqlNettyServer = new MysqlNettyServer(mysqlServiceHandler, port);
        mysqlNettyServer.init();
        return mysqlNettyServer;
    }


}
