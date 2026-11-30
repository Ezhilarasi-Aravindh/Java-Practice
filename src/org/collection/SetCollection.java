package org.collection;

import java.util.HashSet;
import java.util.Set;

public class SetCollection {
	public static void main(String[] args) {
		Set l1=new HashSet();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(20);
		l1.add(40);
		l1.add(10);
		l1.add(50);
		System.out.println(l1);
		System.out.println(l1.contains(20));
		System.out.println(l1.contains(100));
		System.out.println(l1.size());
		System.out.println(l1.remove(30));
		System.out.println(l1.add(60));
		System.out.println(l1);
		for(Object a:l1)
		{
			System.out.println(a);
		}
		l1.clear();
		System.out.println(l1);
		
		
	}

}
