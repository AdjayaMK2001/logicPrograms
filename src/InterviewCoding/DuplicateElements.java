package InterviewCoding;

public class DuplicateElements {

	public static void main(String[] args) {
		int arr[]= {3,10,3,5,7,9,9,3};
        boolean printed[] = new boolean[arr.length];
        for(int i =0;i<arr.length;i++){
            if(printed[i]) continue;
            boolean isDuplicate=false;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    printed[j]=true;
                    isDuplicate=true;
                }
            }
            if(isDuplicate){
                System.out.println(arr[i]);
            }
        }

	}

}
