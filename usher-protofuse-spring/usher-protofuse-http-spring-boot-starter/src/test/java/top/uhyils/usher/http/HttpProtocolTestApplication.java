package top.uhyils.usher.http;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月22日 14时43分
 */
@SpringBootApplication
@EnableScheduling
public class HttpProtocolTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(HttpProtocolTestApplication.class, args);
    }
}
