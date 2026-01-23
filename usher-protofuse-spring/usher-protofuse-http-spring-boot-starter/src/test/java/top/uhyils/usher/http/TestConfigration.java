package top.uhyils.usher.http;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月18日 15时29分
 */
@Configuration
public class TestConfigration {

    @Bean
    public TestHttpProtofuseHandler mysqlProtofuseHandler() {
        return new TestHttpProtofuseHandler();
    }

}
