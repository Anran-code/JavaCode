package com.ranan.question4;

import lombok.Data;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Data
public class Liquid {
    private String name;
    private int weight;
    private int wealth;
    private double density; // 价值密度

    public Liquid(String name, int weight, int wealth) {
        this.name = name;
        this.weight = weight;
        this.wealth = wealth;
        this.density = calDensity();
    }

    private double calDensity() {
        BigDecimal wgt = BigDecimal.valueOf(this.weight);
        BigDecimal wlh = BigDecimal.valueOf(this.wealth);
        return wlh.divide(wgt,2,RoundingMode.HALF_UP).doubleValue();
    }

    @Override
    public String toString() {
        return "{" + name + ", " +
                weight + ", " +
                wealth + ", " +
                density + "}";
    }
}
