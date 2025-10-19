package com.testing.unittesting.business;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.testing.unittesting.data.SomeDataService;

class SomeDataServiceStub implements SomeDataService{

	@Override
	public int[] retrieveAllData() {
		return new int[] {1, 2, 3};
	}
}
class SomeDataServiceEmptyStub implements SomeDataService{

	@Override
	public int[] retrieveAllData() {
		return new int[] {};
	}
}
class SomeDataServiceSingleValueStub implements SomeDataService{

	@Override
	public int[] retrieveAllData() {
		return new int[] {2};
	}
}
public class SomeBusinessStubTest {
	@Test
	public void calculateSumUsingSomeDataService_basic() {
		SomeBusinessImpl business = new SomeBusinessImpl();
		business.setSomeDataService(new SomeDataServiceStub());
		int actualResult = business.calculateSumUsingDataService();
		int expectedResult = 6;
		assertEquals(expectedResult, actualResult);
	}
	@Test
	public void calculateSumUsingSomeDataService_Empty() {
		SomeBusinessImpl business = new SomeBusinessImpl();
		business.setSomeDataService(new SomeDataServiceEmptyStub());
		int actualResult = business.calculateSumUsingDataService();//new int[]{}
		int expectedResult = 0;
		assertEquals(expectedResult, actualResult);
	}
	
	@Test
	public void calculateSumUsingSomeDataService_SingleValue() {
		SomeBusinessImpl business = new SomeBusinessImpl();
		business.setSomeDataService(new SomeDataServiceSingleValueStub());
		int actualResult = business.calculateSumUsingDataService();//new int[] {2}
		int expectedResult = 2;
		assertEquals(expectedResult, actualResult);
	}
}
