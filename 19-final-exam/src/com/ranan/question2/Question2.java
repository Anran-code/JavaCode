package com.ranan.question2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class Question2 {
    /**
     * 第二题（题目标题标注 15 分）：囚犯淘汰与幸存者
     *
     * 题目要求：
     * 1. 依次随机生成 100 名囚犯的编号。编号范围为 1～200，且不能重复；
     *    让他们按生成顺序站成一排，位置从 1 开始计数。
     * 2. 第一轮删除当前队列中所有奇数位置的人。
     * 3. 剩下的人保持原有的相对顺序，重新从位置 1 开始计数，
     *    再删除所有奇数位置的人；如此重复，直到只剩 1 人。
     * 4. 输出幸存者的编号，以及他第一次站队时的位置。
     *
     * 图片列出的评分点：
     * - 生成 100 个不重复的随机编号并完成站队：3 分。
     * - 成功删除奇数位置的数据：5 分。
     * - 正确得到幸存者编号和最初位置：2 分。
     * 注：图片标题写 15 分，以上列出的分值合计为 10 分。
     */
    public static void main(String[] args) {
        // 题目分析：
        // 1.这个题目要求保留顺序，但又要求不重复，这里使用LinkedHashSet来实现
        // 2.删除操作属于边遍历，边删除，注意使用iterator的remove方法来避免并发错误（或采取倒顺序删除）
        // 3.我能想到的查询最初位置，使用map来维护囚犯编号到最初位置的映射
        LinkedHashSet<Integer> set = getSequence();
        HashMap<Integer,Integer> map = getMap(set);
        killPrisoner(set,map);
    }

    public static LinkedHashSet<Integer> getSequence() {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        while(set.size() < 100) {
            set.add((int) (Math.random() * 200 + 1));
        }
        System.out.println("初始序列为：" + set);
        return set;
    }

    public static HashMap<Integer,Integer> getMap(LinkedHashSet<Integer> set) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int i = 1;
        for(int num : set) {
            map.put(num,i++);
        }
        return map;
    }

    public static void killPrisoner(LinkedHashSet<Integer> set,HashMap<Integer,Integer> map) {
        while(set.size() > 1) {
            Iterator<Integer> it = set.iterator();
            int i = 1; // 计数器
            while(it.hasNext()) {
                it.next();
                if(i % 2 == 1) {
                    it.remove();
                }
                i++;
            }
        }
        System.out.println("幸存者编号：" + set.getFirst());
        System.out.println("幸存者最初位置：" + map.get(set.getFirst()));
    }
}
