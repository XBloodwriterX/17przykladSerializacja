package com.example.a17przykladserializacja;

import java.io.Serializable;

public class MyData implements Serializable {
    private String name;
    private Integer number;
    private Double decimal;
    private boolean flag;

    public MyData(String name, Integer number, Double decimal, boolean flag) {
        this.name = name;
        this.number = number;
        this.decimal = decimal;
        this.flag = flag;
    }

    public String getName() {
        return name;
    }

    public Integer getNumber() {
        return number;
    }

    public Double getDecimal() {
        return decimal;
    }

    public boolean isFlag() {
        return flag;
    }

    @Override
    public String toString() {
        return "MyData{" +
                "name='" + name + '\'' +
                ", number=" + number +
                ", decimal=" + decimal +
                ", flag=" + flag +
                '}';
    }
}
