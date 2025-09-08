
public class AboutString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String is an object that has seq of characters
		//String literal
		
		String s="Anila Ajo";
		String s1="Anila Ajo";//in backend it creates only one obj
		
		String s2=new String("Anila Ajo");//it creates new obj and m/y space
		
		String[] splitArray=s.split(" ");
		for(int i=0;i<splitArray.length;i++) {
			System.out.println(splitArray[i]);
		}
		for(int i=0;i<s.length();i++) {
			System.out.println(s.charAt(i));
		}
		
		for(int i=s.length()-1;i>=0;i--) {
			System.out.println(s.charAt(i));
		}

	}

}
