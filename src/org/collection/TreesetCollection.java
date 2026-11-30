package org.collection;

import java.util.Set;
import java.util.TreeSet;

public class TreesetCollection {
	public static void main(String[] args) {
		Set<Integer> numbers=new TreeSet<>();
		numbers.add(50);
		numbers.add(10);
		numbers.add(30);
		numbers.add(20);
		numbers.add(40);
		numbers.add(10);
		numbers.add(30);
		System.out.println(numbers);
		System.out.println(numbers.size());
		System.out.println(numbers.add(60));
		System.out.println(numbers.remove(20));
		System.out.println(numbers.contains(40));
		for(Integer a:numbers)
		{
			System.out.println(a);
		}
	}

}
