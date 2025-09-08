
public class CoreJavaBrush {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=5;
		String str="anila";
		char ch='w';
		double d=9.8;
		boolean bool=true;
		
		System.out.println(num);
		System.out.print(d);
		System.out.println(" " +bool);
		System.out.println(str);
		System.out.println(ch);
		
		int[] arr=new int[5];
		arr[0]=1;
		arr[1]=11;
		arr[2]=12;
		arr[3]=14;
		arr[4]=17;
		
		int[] arr2= {100,2,4,6,7};
		
		System.out.println(arr[0]);
		System.out.println(arr2[0]);
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		for(int i=0;i<=arr.length-1;i++) {
			System.out.println(arr2[i]);
		}
		
		String[] str1= {"Rahul","Anila","Ajo"};
		System.out.println(str1[0]);
		
		for(String s:str1) {
			System.out.println(s);
		}
		
		for(int i=0;i<str1.length;i++) {
			System.out.println(str1[i]);
		}

	}

}
