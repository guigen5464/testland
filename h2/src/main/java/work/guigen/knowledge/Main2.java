package work.guigen.knowledge;

import org.h2.tools.Server;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 使用内存模式
 */
public class Main2 {
    public static void main(String[] args) throws SQLException, IOException {
        // 配置TCP服务器参数
        String[] tcpArgs = {
                "-tcpPort", "9092",          // 指定端口
                "-tcpAllowOthers",           // 允许其他机器连接
                "-ifNotExists",
                "-tcpDaemon"
        };

        Server server = Server.createTcpServer(tcpArgs).start();

        System.out.println("H2 Database Server started");
        System.out.println("URL: jdbc:h2:tcp://localhost:9092/mem:test");
        System.out.println("Username: sa, Password: (empty)");

        // 创建示例数据库连接
        try (Connection conn = DriverManager.getConnection(
                "jdbc:h2:tcp://localhost:9092/mem:test", "sa", "")) {
            System.out.println("Connected to database!");
        }

        // 保持服务器运行
        System.in.read();
        server.stop();
    }

}
