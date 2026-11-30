package com.ranan.question1;

import java.util.ArrayList;
import java.util.TreeSet;

public class Question1 {
    /**
     * 第一题（15分）：双色球号码生成与中奖判断
     *
     * 题目要求：红球号码为 1～35，蓝球号码为 1～15。
     * 一注双色球号码由 6 个互不重复的红球号码和 1 个蓝球号码组成。
     *
     * 1. 随机生成一注双色球号码：6 个红球号码不能重复，
     *    红球按升序输出，蓝球号码最后输出。
     * 2. 假设中奖号码为：红球 10、12、30、16、7、17，蓝球 12。
     *    判断第 1 步生成的号码中了几个红球、几个蓝球。
     */
    public static void main(String[] args) {
        // 题目分析：
        // 1.对于随机数，用Math.random生成就好
        // 2.先生成6位，然后排序（采用TreeSet），再加入蓝球
        // 3.采用逐位比较确定中奖球数
        int[] nums = {10,12,30,16,7,17,12};

        ArrayList<Integer> list = getRandomSequence();
        System.out.println("随机生成的球序列为：" + list);

        checkPrize(nums,list);
    }

    public static ArrayList<Integer> getRandomSequence() {
        TreeSet<Integer> set = new TreeSet<>();
        while(set.size() < 6) { // 确保有6个不重复的红球
            set.add((int) (Math.random() * 35 + 1));
        }
        ArrayList<Integer> list = new ArrayList<>(set);
        list.add((int) (Math.random() * 15 + 1)); // 转换为依赖于顺序的ArrayList，再加入蓝球
        return list;
    }

    public static void checkPrize(int[] nums,ArrayList<Integer> list) {
        int redPrize = 0, bluePrize = 0;
        ArrayList<Integer> prizeList = new ArrayList<>();
        // 判断蓝球：
        if(nums[6] == list.getLast()) {
            bluePrize = 1;
        }
        // 判断红球：
        for(int i = 0;i < 6;++i) {
            int num = nums[i];
            if(list.subList(0,6).stream().anyMatch(s -> s == num)) { // list.subList(0,6).contains(num)
                redPrize++;
                prizeList.add(num);
            }
        }
        System.out.println("红球中了 " + redPrize + " 个：" + prizeList);
        System.out.println("蓝球中了 " + bluePrize + " 个");
    }
}
