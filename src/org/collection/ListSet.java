package org.collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListSet {
	public static void main(String[] args) {
		List<Integer> ab=new ArrayList();
		ab.add(10);
		ab.add(20);
		ab.add(30);
		ab.add(20);
		ab.add(40);
		ab.add(10);
		ab.add(50);
		ab.add(30);
		System.out.println(ab);
		Set<Integer> abc=new HashSet(ab);
		System.out.println(abc);
		System.out.println(ab.containsAll(abc));
	}

}
