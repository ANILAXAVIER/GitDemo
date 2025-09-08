package day9Feb;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Streams {
	

	public static void main(String args[]) {
		
		//print names which end with a with uppercase
		//Stream.of("Anila","Ajo","Archana","Sam","Don").filter(s->s.endsWith("a")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		List<String> names=Arrays.asList("Anil","Rama","Ajo","Adam");
		
		names.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
	}

}
