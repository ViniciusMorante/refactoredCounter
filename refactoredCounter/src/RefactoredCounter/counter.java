package RefactoredCounter;

import java.util.function.Consumer;

public class counter {
	
	private int start;					
	private int end;
	private int step;
	
	public counter(int start, int end, int step) {
		this.start = start;
		this.end = end;s
		this.step = Math.abs(step);
	}
	
	public void count(Consumer <Integer> consumer) {
		for(int i = start; i <= start; i += step)
			consumer.accept(i);
	}
	
	public void countDown(Consumer <Integer> consumer) {
		for(int i = end; i >= start; i -= step)
			consumer.accept(i);
		
	}
	
	public static void main(String[] args) {
		
		counter counter = new counter (2,10,2);
		
		counter.count((value) -> System.out.println(value));
		System.out.println("----------------");
		counter.countDown((value) -> System.out.println(value));
	}
	
} 