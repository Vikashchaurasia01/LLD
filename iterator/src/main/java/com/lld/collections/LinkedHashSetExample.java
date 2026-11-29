package com.lld.collections;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {
    public static void main(String[] args) {
        Set<Integer> set = new LinkedHashSet<>();
        set.add(2);
        set.add(10);
        set.add(77);
        set.add(20);
        set.add(5);

        // Common to all collection classes
        Iterator<Integer> itr = set.iterator();
        while(itr.hasNext()) {
            int val = itr.next();
            System.out.println(val);
        }
    }
}
