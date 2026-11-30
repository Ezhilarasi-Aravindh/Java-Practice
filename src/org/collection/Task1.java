package org.collection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Task1 {
public static void main(String[] args) {
	List l1=new ArrayList();
	l1.add(10);
	l1.add(20);
	l1.add(30);
	l1.add(40);
	l1.add(50);
	List l2=new ArrayList();
	l2.add(30);
	l2.add(40);
	l2.add(50);
	l2.add(60);
	l2.add(70);
	Set s1=new HashSet(l1);
	Set s2=new HashSet(l2);
	System.out.println(l1.add(l2));
	System.out.println(l1);
	System.out.println(l1.retainAll(l2));
	System.out.println(l1);
	//System.out.println(l1.removeAll(l2));
	l1.clear();
	System.out.println(l1);
}
}
