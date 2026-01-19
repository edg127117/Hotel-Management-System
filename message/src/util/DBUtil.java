package util;

import com.zaxxer.hikari.HikariDataSource;

public class DBUtil {
    public static HikariDataSource getDataSource() {
        HikariDataSource dataSource=new HikariDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/szb");
        dataSource.setUsername("root");
        dataSource.setPassword("edg127117");
        return dataSource;
    }
}
