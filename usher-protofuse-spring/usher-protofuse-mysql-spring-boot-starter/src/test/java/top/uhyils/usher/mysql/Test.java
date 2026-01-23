package top.uhyils.usher.mysql;


import java.sql.Connection;
import java.sql.DriverManager;

/**
 * @author uhyils 「247452312@qq.com」
 * @date 文件创建日期 2025年10月22日 14时44分
 */
public class Test {


    @org.junit.jupiter.api.Test
    public void test() throws Exception {
        String url = "jdbc:mysql://localhost:7951/db1?useUnicode=true&characterEncoding=utf-8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai";
        String user = "root";
        String password = "admin";
        String sql = "select * from tb1";
        // mysql jdbc 链接本地数据库 并执行sql
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection(url, user, password);
        java.sql.Statement statement = connection.createStatement();
        java.sql.ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()) {
            System.out.println(resultSet.getString("result"));
        }
        connection.close();
    }

}
