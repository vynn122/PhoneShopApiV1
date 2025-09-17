package com.vynn.phoneshop.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class GeneralUtilTest {

	@Test
	public void TestToIntegerList() {
		// given
		List<String> name = List.of("Mey", "Ling", "Nika", "Fa");
		// when
		List<Integer> list = GeneralUtil.toIntegerList(name);
		// then
		assertEquals(4, list.size());
		assertEquals(3, list.get(0));
		assertEquals(4, list.get(1));
		assertEquals(4, list.get(2));
		assertEquals(2, list.get(3));
	}
	
	@Test
	public void TestGetEvenNumber() {
		//given 
		List<Integer> listNum = List.of(3,4,6,10,11,13);
		// when
		List<Integer> evenNumber = GeneralUtil.getEvenNumber(listNum);
		
		/// assert ng expect
		assertEquals(3, evenNumber.size());
		assertEquals(4, evenNumber.get(0));
		assertEquals(6, evenNumber.get(1));
		assertEquals(10, evenNumber.get(2));
	}

}
