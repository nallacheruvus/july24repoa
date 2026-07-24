package co.sa.cls;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

interface IFaceA{
	int m1(int a,int b);
}

public class MnClsC {
	public static void main(String[] args) throws IOException {
		Path filePath=Paths.get("C://","delhiofficefiles//","tesSatish.txt");
		String fin="";
		for (int i = 0; i < 100; i++) {
			fin+="Log("+i+")="+Math.log(i)+";";
		}
		Files.writeString(filePath, fin);
		String cont=Files.readString(filePath);
		System.out.println(cont);
	}

	private static void methC() {
		IFaceA aa=(var a,var b)->a+b;
	}

	private static void methB() {
		System.out.println("*".repeat(50));
		String k="";
		System.out.println(k.isBlank());
		String l="     jay";
		System.out.println(l.strip());
		System.out.println(l.stripTrailing());
		String jj="Iam commodore 90 computer can you start me\nHey Iam fan of it\n Are you?";
		Stream s=jj.lines();
//		s.forEach(System.out::println);
		List ls=(List) s.collect(Collectors.toList());
		System.out.println(Arrays.toString(ls.toArray()));
	}

	private static void methA() {
		List<Integer> li=List.of(21, 22, 23, 24, 25);//Immutable 
//		li.add(55);
		System.out.println(li);
		List lia=Arrays.asList(new Integer[] {1,2,3,4,5,6,7,8,9,10}).stream().collect(Collectors.toUnmodifiableList());
//		lia.add(33);
		//parallel gc -> g1gc
	}
}
