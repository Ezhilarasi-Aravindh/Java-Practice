package org.collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetComparison {
	public static void main(String[] args) {
		Set<Integer> a = new HashSet();
		Set<Integer> b= new LinkedHashSet();
		Set<Integer> c= new TreeSet();
		a.add(40);
		a.add(10);
		a.add(30);
		a.add(20);
		a.add(50);
		a.add(10);
		a.add(30);
		System.out.println(a);
		b.add(40);
		b.add(10);
		b.add(30);
		b.add(20);
		b.add(50);
		b.add(10);
		b.add(30);
		System.out.println(b);
		c.add(40);
		c.add(10);
		c.add(30);
		c.add(20);
		c.add(50);
		c.add(10);
		c.add(30);
		System.out.println(c);
		
		
		
		
		
	}

}
