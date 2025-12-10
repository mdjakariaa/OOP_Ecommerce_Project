package utils;

import java.util.*;

public class Logger<T> {
    private List<T> logs = new ArrayList<>();
    public void add(T log) { logs.add(log); }
    public List<T> getAll() { return logs; }
    public void showAll() {
        System.out.println("=== LOGS ===");
        for (T t : logs) System.out.println(t);
    }
}