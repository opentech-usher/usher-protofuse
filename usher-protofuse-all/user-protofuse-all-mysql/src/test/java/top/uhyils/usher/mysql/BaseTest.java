package top.uhyils.usher.mysql;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


/**
 * @author uhyils <247452312@qq.com>
 * @version 1.0
 * @date 文件创建日期 2021年09月05日 18时20分
 */

//@ContextConfiguration(locations = {"classpath:application.yml"})
@SpringBootTest
public class BaseTest {

    private Long start;

    @BeforeEach
    public void setUp() throws Exception {
        start = System.currentTimeMillis();
    }

    @AfterEach
    public void tearDown() throws Exception {
    }

    @Test
    public void test() {
    }
}
