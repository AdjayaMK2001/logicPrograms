package javaInterview;

import java.util.HashSet;
import java.util.Set;

public class FirstDuplicateElements {

	public static void main(String[] args) {
		int arr[] = {4, 5, 1, 2, 5, 1, 3};
		Set<Integer> set = new HashSet<>();
		for(int num:arr) {
			if(set.contains(num)) {
				System.out.println("First duplicate: "+num);
				return;
			}
			else {
				set.add(num);
			}
		}
		System.out.println("No repeated element found");
	}

}
