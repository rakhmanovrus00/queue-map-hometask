package tasktwo;

import java.util.*;

public class Main {
    public static Map<String, Integer> toHashMap(String[] list) {
        Map<String, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < list.length; i++) {
            if (hashMap.get(list[i]) != null) {
                Integer temp = hashMap.remove(list[i]);
                hashMap.put(list[i], ++temp);
                continue;
            }
            hashMap.put(list[i], 1);
        }
        return hashMap;
    }
    public static void main(String[] args) {
        String[] languages = {
                "Java", "Go", "PHP", "Js", "Java", "Js", "C#", "Java"
        };
        Map<String, Integer> map = toHashMap(languages);
        System.out.println(map);

    }
}
