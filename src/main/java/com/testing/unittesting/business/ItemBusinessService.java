package com.testing.unittesting.business;

import org.springframework.stereotype.Component;

import com.testing.unittesting.model.Item;

@Component
public class ItemBusinessService {

	public Item retrieveItem() {
		return new Item(1, "Ball", 10, 100);
	}


}
