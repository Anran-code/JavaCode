package com.ranan.question4;

import java.util.ArrayList;
import java.util.Collections;

public class Question4 {
    /**
     * 第四题（20 分）：取 10 升液体的最高价值
     *
     * 现有若干种液体，每种液体都有重量（升）和总价值。
     * 只能从下列液体中共取 10 升；每种液体可以不取、全取或只取一部分。
     * 求取出的 10 升液体的最高总价值，并列出液体组成和各自取用的升数。
     *
     * 请按以下顺序把数据加入程序：
     * 名称    重量（升）  总价值
     * 水          4         24
     * 牛奶        8        160
     * 五粮液      2       4000
     * 可乐        6        108
     * 茅台        1       4000
     *
     * 功能要求：
     * 1. 按表格顺序添加每种液体的数据；可以创建对象封装，存入 ArrayList。
     * 2. 计算 10 升液体的最高总价值，并输出选了哪些液体、各取多少升。
     */
    public static void main(String[] args) {
        // 1. 按题目顺序准备液体数据。
        ArrayList<Liquid> list = new ArrayList<>();
        Collections.addAll(list,
                new Liquid("水",4,24),
                new Liquid("牛奶",8,160),
                new Liquid("五粮液",2,4000),
                new Liquid("可乐",6,108),
                new Liquid("茅台",1,4000));
        // 2. 计算取满 10 升时的最高价值，并输出取用方案。
        // 按照density倒序排序
        list.sort((o1,o2) -> Double.compare(o2.getDensity(), o1.getDensity()));
        System.out.println(list);
        int volume = 10;
        int index = 0;
        double total = 0;
        while(volume > 0) {
            Liquid l = list.get(index);
            if(volume - l.getWeight() >= 0) { // 能拿全部就拿
                System.out.println("取" + l.getName() + " " + l.getWeight() + " 升");
                index++;
                volume -= l.getWeight();
                total += l.getWealth();
            } else {
                System.out.println("取" + l.getName() + " " + volume + " 升");
                total += l.getDensity() * volume;
                volume = 0;
            }
        }
        System.out.println("总价值为：" + total + " 元");
    }
}
