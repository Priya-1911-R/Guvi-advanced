package StreamExample;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public  class ExpStream {
	
	public static void main(String args[]) {
		List<Integer> list=Arrays.asList(12,34,56,78,34,56,90,12,3,5,3);
		
		list.stream().filter(e ->(e%2==0)).forEach(e ->System.out.print(e+","));
		System.out.println();
		
		List<String> str=Arrays.asList("12","13","78","56","45","89","12","13");
		
		List<Integer> sorted=list.stream().sorted().toList();
		System.out.println("sorted="+sorted);
		
		List<Integer> reverse=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("reverse="+reverse);	
		
		List<Integer> result=str.stream().map(Integer::parseInt).collect(Collectors.toList());
		System.out.println("result="+result);
		
		List<Integer> distinct=str.stream().map(Integer::parseInt).distinct().collect(Collectors.toList());
		System.out.println("distinct="+distinct);
		
		List<Integer> limit=list.stream().limit(4).collect(Collectors.toList());
		System.out.println("limit="+limit);
		
		List<Integer> skip=list.stream().skip(3).collect(Collectors.toList());
		System.out.println("skip="+skip);
		
		List<List<Integer>> listOfList=Arrays.asList(Arrays.asList(12,13,78,90),Arrays.asList(89,67,45,23));
		System.out.println("listOfList="+listOfList);
		
		List<Integer> flagMap=listOfList.stream().flatMap(List::stream).collect(Collectors.toList());
		System.out.println("flatMap="+flagMap);
		
		
		List<Integer> list1=Arrays.asList(12,14,89,67);
		int sum=list1.stream().reduce(0, (a,b)->(a+b));
		System.out.println("sum="+sum);
		
		int max=list1.stream().reduce(Integer::max).orElse(Integer.MAX_VALUE);
		System.out.println("max="+max);
		
		int min=list1.stream().reduce(Integer::min).orElse(Integer.MIN_VALUE);
		System.out.println("min="+min);
		
		long count=list.stream().count();
		System.out.println("count="+count);
		
		Object[] arr=list.stream().toArray();
		System.out.println("arr.length="+arr.length+",arr[0]="+arr[0]);
		
		
		List<String> strList=Arrays.asList("Hii","Welcome","Too","Java");
		List<String> result1=strList.stream().sorted(Comparator.comparing(String::length)).toList();
		System.out.println("result1="+result1);
		
		List<String> strList1=Arrays.asList("Hii","Welcome","Too","Java");
		List<String> result2=strList.stream().sorted().toList();
		System.out.println("result1="+result2);
		
		str=Arrays.asList("12","31","34","55","67","45","89","45","55");
		Map<String,Long> frequency=str.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println("frequancy="+frequency);
		
	}



}
