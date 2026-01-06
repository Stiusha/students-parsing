package org.example.utils;

import java.util.ArrayList;
import java.util.List;

public class ListManager {

    public <T> List<List<T>> splitListByGroups(List<T> list, int groupsCount) {
        if (groupsCount <= 0) {
            throw new IllegalArgumentException("Количество групп должно быть > 0");
        }

        List<List<T>> groups = new ArrayList<>();

        for (int i = 0; i < groupsCount; i++) {
            groups.add(new ArrayList<>());
        }

        for (int i = 0; i < list.size(); i++) {
            groups.get(i % groupsCount).add(list.get(i));
        }

        return groups;
    }

    public  <T> void printGroups(List<List<T>> groups) {
        System.out.println();
        for (int i = 0; i < groups.size(); i++) {
            System.out.println("Group " + (i + 1));
            groups.get(i).forEach(System.out::println);
        }
    }

}
