package day4;

public class MethodsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//why method-reusable code
		MethodsDemo d=new MethodsDemo();
		String name=d.getData();
		System.out.println(name);
		
		getData2();
		
		MethodsDemo2 d1=new MethodsDemo2();
		d1.getUserData();
		
		
	}
	
	//write outside
	public String getData() {
		System.out.println("Hello World");
		return "Anila";
		
	}
	//once method is marked as static it will move to class level and not object level. hence now obj is no
	//required to invoke the method
	public static String getData2() {
		System.out.println("Hello World");
		return "Anila";
		
	}
	

}
