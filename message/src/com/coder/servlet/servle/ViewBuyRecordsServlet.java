package com.coder.servlet.servle;

import com.coder.servlet.BuyRecords;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/buy_view")
public class ViewBuyRecordsServlet extends HttpServlet {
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

        String sql="select * from buy_records";
        try {
            List<BuyRecords> list = runner.query(sql, new BeanListHandler <BuyRecords>(BuyRecords.class));
            StringBuffer sbf=new StringBuffer();
            sbf.append("<table width='800' border='1' align='center'>")
                    .append("<tr><td>序号</td>")
                    .append("<td>用户姓名</td>")
                    .append("<td>购买时间</td>")
                    .append("<td>购买数量</td>")
                    .append("<td>IP地址</td></tr>");
            int index=1;
            for (BuyRecords records : list) {
                sbf.append("<tr>")
                        .append("<td>").append(index++).append("</td>")
                        .append("<td>").append(records.getUsername()).append("</td>")
                        .append("<td>").append(records.getBuy_time()).append("</td>")
                        .append("<td>").append(records.getBuy_num()).append("</td>")
                        .append("<td>").append(records.getIp()).append("</td>")
                        .append("</tr>");
            }
            sbf.append("</table>");
            sbf.append("<a href='buy.html'>继续购买</a>");
            out.println(sbf);
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
