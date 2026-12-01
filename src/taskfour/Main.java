package taskfour;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void printStudentByAge(Map<String, Integer> map, int age) {
        for (var student : map.entrySet()) {
            if (student.getValue() >= age) {
                System.out.println("Student: " + student.getKey() + " | " + student.getValue());
            }
        }
    }
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Aigerim", 19);
        map.put("Kutman", 22);
        map.put("Meerim", 20);
        map.put("Mukhammed", 18);

        printStudentByAge(map, 20);

    }
}
