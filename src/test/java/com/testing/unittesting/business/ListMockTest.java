package com.testing.unittesting.business;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.atMost;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.verification.VerificationMode;

public class ListMockTest {
	List<String> mockList = Mockito.mock(List.class);

	@Test
	public void size_basic() {
		when(mockList.size()).thenReturn(5);
		assertEquals(5, mockList.size());

	}
	
	@Test
	public void returnDifferentValues() {
		when(mockList.size()).thenReturn(5).thenReturn(10);
		assertEquals(5, mockList.size());
		assertEquals(10, mockList.size());
	}
	
	@Test
	public void returnWithParameters() {
		when(mockList.get(0)).thenReturn("firstElement");
		assertEquals("firstElement", mockList.get(0));
		assertEquals(null, mockList.get(1));
	}
	@Test
	public void returnWithGenericParameters() {
		when(mockList.get(anyInt())).thenReturn("element");
		assertEquals("element", mockList.get(0));
		assertEquals("element", mockList.get(1));
	}
	
	@Test
	public void verificationBasics() {
		String value1 = mockList.get(0);
		String value2 = mockList.get(1);
		
		verify(mockList).get(0);
		verify(mockList, times(2)).get(anyInt());
		verify(mockList, atLeast(1)).get(anyInt());
		verify(mockList, atMost(2)).get(anyInt());
		verify(mockList, never()).get(2);
	}
	
	@Test
	public void argumentCapturing() {
		//SUT
		mockList.add("element1");
		mockList.add("element2");
		
		//Verification
		ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
		verify(mockList, times(2)).add(captor.capture());
		
		List<String> allValues = captor.getAllValues();
		assertEquals("element1", allValues.get(0));
		assertEquals("element2", allValues.get(1));
	}
	@Test
	public void spying() {
		ArrayList arrayListSpy = spy(ArrayList.class);
		arrayListSpy.add("Test");
		System.out.println(arrayListSpy.get(0));
		System.out.println(arrayListSpy.size());
		arrayListSpy.add("Test1");
		arrayListSpy.add("Test2");
		System.out.println(arrayListSpy.size());
		
		when(arrayListSpy.size()).thenReturn(5);
		System.out.println(arrayListSpy.size());
		
		arrayListSpy.add("Test3");
		System.out.println(arrayListSpy.size());
		
		verify(arrayListSpy).add("Test3");
		
	}
}
