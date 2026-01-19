package com.coder.servlet;

import jdk.jshell.execution.LoaderDelegate;

import java.time.LocalDateTime;

public class BuyRecords {
    private Integer id;
    private String username;
    private LocalDateTime buy_time;
    private Integer buy_num;
    private String ip;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getBuy_time() {
        return buy_time;
    }

    public void setBuy_time(LocalDateTime buy_time) {
        this.buy_time = buy_time;
    }

    public Integer getBuy_num() {
        return buy_num;
    }

    public void setBuy_num(Integer buy_num) {
        this.buy_num = buy_num;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }
}
