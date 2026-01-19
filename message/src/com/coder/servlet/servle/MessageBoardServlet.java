package com.coder.servlet.servle;

import com.zaxxer.hikari.HikariDataSource;
import org.apache.commons.dbutils.QueryRunner;

import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

@WebServlet(name = "MessageBoardServlet", value = "/x")
public class MessageBoardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 这里处理 GET 请求
        com.mysql.cj.jdbc.Driver driver;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 这里处理 POST 请求
        request.setCharacterEncoding("utf-8");
//设置响应内容类型是网页
        response.setContentType("text/html");
//设置响应编码
        response.setCharacterEncoding("UTF-8");
//获取打印流
        String nickName=request.getParameter("nickName");
        String content=request.getParameter("content");
        String ip=request.getRemoteAddr();
        PrintWriter out=response.getWriter();

        HikariDataSource dataSource=new HikariDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/szb");
        dataSource.setUsername("root");
        dataSource.setPassword("edg127117");
//获取apache DBUtils中的QueryRunner工具类
        QueryRunner runner=new QueryRunner(dataSource);
        String sql = "insert into message(nickname,content) values(?,?)";
        try{
            int update=runner.update(sql,nickName,content);
            out.println(update>0?"留言成功":"留言失败");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}