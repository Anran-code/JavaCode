package com.ranan.question3;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Data
public class Service {
    private final ArrayList<Student> list = new ArrayList<>();
    private final HashMap<String,Integer> map = new HashMap<>(); // 建立景点到访问次数的映射

    public Service(String info) {
        initList(info);
    }

    // 业务一：解析给定字符串
    private void initList(String info) {
        String[] lines = info.split("#"); // 先逐行解析
        for(String line : lines) {  // 拆解为学生对象
            String[] items = line.split(",");
            // System.out.println(Arrays.toString(items));
            try { // 类型转换
                Long id = Long.parseLong(items[0]);
                String name = items[1];
                char sex = items[2].charAt(0);
                DateTimeFormatter dft = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                LocalDateTime time = LocalDateTime.parse(items[3],dft);
                String[] attractions = items[4].split("-");
                list.add(new Student(id,name,sex,time,attractions));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(list);
    }

    // 业务二：遍历学生集合，统计并输出每个景点被选择的次数
    public void showList() {
        map.clear(); // 每次从零开始统计，避免重复调用时次数累加
        for(Student student : list) {
            for(String attraction : student.getAttractions()) {
                // 更简洁的等价写法：map.merge(attraction, 1, Integer::sum);
                // 键不存在时存入 1；已存在时把原次数与 1 相加。
                // 第一次写入
                if(!map.containsKey(attraction)) {
                    map.put(attraction,1);
                } else { // 重复计数
                    map.put(attraction,map.get(attraction) + 1);
                }
            }
        }
        // 遍历
        for(Map.Entry<String,Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // 业务三：找出想去人数最多的景点，并输出没有选择该景点的学生
    public void findMaxAndShow() {
        // 可以直接找次数最大的键值对，省去“先找最大次数、再反查景点”：
        // Map.Entry<String, Integer> mostPopular = map.entrySet().stream()
        //         .max(Map.Entry.comparingByValue()).orElseThrow();
        // String attraction = mostPopular.getKey();
        // 前提是 showList() 已经统计过；空 map 调用 orElseThrow() 会抛异常。
        int max = map.values().stream().max(Integer::compareTo).get(); // 其实一定有最大值
        // System.out.println(max);
        // 根据数量查找景区
        String attraction = map.keySet().stream().filter(s -> map.get(s) == max).findFirst().orElse("");
        System.out.println(attraction + "的人数最多");
        // 输出没有去attraction的人
        ArrayList<String> l = new ArrayList<>();
        for(Student student : list) {
            if(Arrays.stream(student.getAttractions()).noneMatch(s -> s.equals(attraction))) {
                l.add(student.getName());
            }
        }
        System.out.println("没有去" + attraction + "的人有: " + l);
    }
}
