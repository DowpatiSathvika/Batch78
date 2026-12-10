package com.arrays;

public class CombinationOfArray {

	public static void main(String[] args) {
		 int[] arr = {5, 1, -5, 7, 9, 8};

	        for (int i = 0; i < arr.length; i++) {

	            for (int j = 0; j < 3; j++) {

	                System.out.print(arr[(i + j) % arr.length] + " ");
	            }

	            System.out.println();
	        }
	    }
	}


//public static void main(String[] args) {
//
//    int[] arr = {5, 1, -5, 7, 9, 8};
//
//    for (int i = 0; i < arr.length; i++) {
//
//        for (int j = 0; j < 3; j++) {
//
//            int index = i + j;
//
//            if (index >= arr.length) {
//                index = index - arr.length;
//            }
//
//            System.out.print(arr[index] + " ");
//        }
//
//        System.out.println();
//    }
//}
//}

//int maxsum = 0;
//int k = sc.nextInt();
//for(int i=0;i<arr.length;i++) {
//	int x = i;
//	int sum =0;
//	for(int j=0;j<=k;j++) {
//		sum+=arr[x];
//		x++;
//		if(x==arr.length) {
//			x=0;
//		}
//		if(sum>maxsum) {
//			maxsum=sum;
//		}
//	}
//}















