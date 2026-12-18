
package com.rays.test;

import com.rays.model.UserModel;

public class TestDelete {
	public static void main(String[] args) {
		testDelete();
	}

	private static void testDelete() {
		UserModel model = new UserModel();
		model.delete(1);
	}

}
