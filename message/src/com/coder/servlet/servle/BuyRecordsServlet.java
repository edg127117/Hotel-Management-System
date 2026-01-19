package com.coder.servlet.servle;

import com.zaxxer.hikari.HikariDataSource;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;
import util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDateTime;

@WebServlet("/buy_save")
public class BuyRecordsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        resp.setContentType("text/html");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();

        QueryRunner runner = new QueryRunner(DBUtil.getDataSource());
        String username=req.getParameter("username");
        String buyNum=req.getParameter("buyNum");
        String ip=req.getRemoteAddr();
        LocalDateTime dateTime=LocalDateTime.now();
        String sql="select count(*) from buy_records where ip=?";
        try {
            Long query = runner.query(sql, new ScalarHandler <Long>(), ip);
            if (query>0){
                out.println("该IP地址已经购买过商品");
            }else{
                sql="insert into buy_records values(default,?,?,?,?)";
                int update = runner.update(sql, username, dateTime, buyNum, ip);
                out.println(update>0?"保存购买记录成功":"保存购记录失败");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
