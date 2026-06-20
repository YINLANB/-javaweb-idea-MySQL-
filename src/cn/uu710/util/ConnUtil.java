package cn.uu710.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 数据库连接工具类
 */
public class ConnUtil {
    private static String DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver";
    private static String URL = "jdbc:mysql://localhost:3306/student_ability_info?useUnicode=true&serverTimezone=GMT%2B8&characterEncoding=utf8";
    private static String USER_NAME = "root";
    private static String PASSWORD = "123456";

    // 使用 ThreadLocal 为每个线程维护独立的数据库连接，避免线程安全问题
    private static ThreadLocal<Connection> connHolder = new ThreadLocal<>();

    static {
        //装载mysql的驱动类
        try {
            Class.forName(DRIVER_CLASS_NAME);
        } catch (ClassNotFoundException e) {
            System.out.println("驱动类装载错误！！！！");
            e.printStackTrace();
        }
    }

    /**
     * 获取数据库连接（每个线程独立）
     *
     * @return
     * @throws SQLException
     */
    public static Connection getConn() throws SQLException {
        Connection conn = connHolder.get();
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
            connHolder.set(conn);
        }
        return conn;
    }

    /**
     * 关闭数据库连接（关闭当前线程的连接）
     */
    public static void closeConn() {
        Connection conn = connHolder.get();
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            connHolder.remove();
        }
    }
}
