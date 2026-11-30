package org.collection;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashList {
public static void main(String[] args) {
	Set<String> courses=new LinkedHashSet();
	courses.add("JAVA");
	courses.add("SELENIUM");
	courses.add("API");
	courses.add("JAVA");
	courses.add("SQL");
	courses.add("SELENIUM");
	courses.add("PYTHON");
	System.out.println(courses);
	System.out.println(courses.size());
	System.out.println(courses.contains("JAVA"));
	System.out.println(courses.remove("API"));
	System.out.println(courses.add("Cucumber"));
	System.out.println(courses);
	for(Object a:courses)
	{
		System.out.println(a);
	}
	
}
}
