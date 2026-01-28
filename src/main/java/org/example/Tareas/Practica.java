package org.example.Tareas;

import java.util.ArrayList;
import java.util.List;

public class Practica {


    public static void main(String[] args) {
        String input = "bbba";
        List<List<String>> partitions = new ArrayList<>();
        backtrack(input, 0, new ArrayList<>(), partitions);

        System.out.println("Particiones posibles de \"" + input + "\":");
        for (List<String> part : partitions) {
            System.out.println(part);
        }
    }


    private static void backtrack(String s, int start, List<String> current, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            String substring = s.substring(start, end);
            current.add(substring);
            backtrack(s, end, current, result);
            current.remove(current.size() - 1);
        }
    }
}






