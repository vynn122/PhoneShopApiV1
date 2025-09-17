package com.vynn.phoneshop.util;

import java.util.List;

public class GeneralUtil {
	
	
	public static List<Integer> toIntegerList(List<String> list){
		return list.stream().map(n -> n.length()).toList();
	}
	public static List<Integer> getEvenNumber(List<Integer> list){
		return list.stream().filter(num -> num%2 ==0).toList();
		
	}

}
