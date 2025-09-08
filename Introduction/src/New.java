import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class New {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr=new int[5];
		arr[0]=1;
		arr[1]=11;
		arr[2]=12;
		arr[3]=14;
		arr[4]=17;
		
		
		
		System.out.println(arr[0]);
		
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println(arr[i]);
				break;
			}
			else {
				System.out.println(arr[i]+ "cannot be multiplied by 2");
			}
		}
		
		ArrayList<String> a=new ArrayList();
		a.add("Anila Ajo");
		a.add("Anila ");
		a.add(" Ajo");
		a.add("Ajo");
		a.add("Ajo0");
		
		//System.out.println(a.get(4));
		
		for(int i=0;i<a.size();i++) {
			System.out.println(a.get(i));
			
		}
		
		for(String val:a) {
			System.out.println(val);
		}
		
		System.out.println(a.contains("Ajo"));
		
		String[] strval= {"Rahul","Anila","Ajo"};
		List<String> nameArrayList=Arrays.asList(strval);
		System.out.println(nameArrayList.contains("Anila"));
		
		
		

	}

}
