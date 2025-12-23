package javaInterview;

import java.util.Arrays;

public class FrequencyUsingSorting {

	public static void main(String[] args) {
        int[] arr = {4, 6, 2, 6, 4, 8, 9,9, 2, 4};
        Arrays.sort(arr);
        
        int count =1;
        for(int i =1;i<arr.length;i++) {
        	if(arr[i]==arr[i-1]) {
        		count++;
        	}
        	else {
        		System.out.println(arr[i-1]+" --> "+count);
        		count =1;
        	}
        }
        System.out.println(arr[arr.length-1]+" --> "+count);
	}

}
