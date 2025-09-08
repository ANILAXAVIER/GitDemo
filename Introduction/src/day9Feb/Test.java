package day9Feb;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Test {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//count the no of a in names
		ArrayList<String> names=new ArrayList<String>();
		names.add("Anila");
		names.add("Ajo");
		names.add("Josey");
		names.add("Deepu");
		names.add("Don");
		//there is no life for intermediate op if there is no terminal op
		//there is life for terminal op only if intermed op is true
		
		names.stream().filter(s->s.length()>4).forEach(s->System.out.println(s));
		names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
		
		Stream.of("Anila","Ajo","Archana","Sam","Don").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		//long d=Stream.of("Anila","Ajo","Archana","Sam","Don").filter(s->System.out.println(s));
		//{
		//	s.startsWith("A");
		//}).count();
		//}
		//System.out.println(d);
		
		
		//directly creating a stream
		
		//Stream.of("Anila","Ajo","Archana","Sam","Don");
		
		//int count=0;
		//for(int i=0;i<names.size();i++)
		//{
		//	String name=names.get(i);
		//	if(name.startsWith("A"))
		//	{
		//		count++;
		//	}
		//}
		//System.out.println(count);
	}

}
