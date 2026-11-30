package com.ranan.question3;

import lombok.Data;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

@Data
@AllArgsConstructor
public class Student {
    private Long id;
    private String name;
    private char sex;
    private LocalDateTime time;
    private String[] attractions;

    @Override
    public String toString() {
        DateTimeFormatter dft = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String time = dft.format(this.time);
        return "{" + id + "," +
                name + "," +
                sex + "," +
                time + "," +
                Arrays.toString(attractions) + "}";
    }
}
