package org.collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListAndSet {
	public static void main(String[] args) {
		List<String> List1=new ArrayList();
		List1.add("Java");
		List1.add("Selenium");
		List1.add("API");
		List1.add("SQL");
		Set<String> Set1=new HashSet();
		Set1.add("Java");
		Set1.add("Python");
		Set1.add("SQL");
		Set1.add("Cucumber");
		System.out.println(List1.addAll(Set1));
		System.out.println(List1);
		System.out.println(Set1.addAll(List1));
		System.out.println(Set1);
		
		
	}

}
