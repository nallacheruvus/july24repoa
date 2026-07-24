package co.sa.cls;

import java.io.IOException;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;

public class MnClsA {
	public static void main(String[] args) throws InterruptedException, IOException, ExecutionException {
//		methA();
//		Optional<ProcessHandle> op=ProcessHandle.of(25472);
//		ProcessHandle p=op.get();
//		ProcessHandle.Info i=p.info();
//		System.out.println(i);
//		Thread.sleep(10000);
		var str=new Integer[] {1,2,3,4,5};
		Function<Integer, Double> funa=(var a)->Math.sqrt(a);
		//Without initialization, with null value initialization
		
		
	}

	private static void methBc() throws IOException, InterruptedException, ExecutionException {
		ProcessBuilder pb=new ProcessBuilder("java","C:\\Users\\satis\\eclipse-workspaceb\\deltajavahk\\ProjKL\\src\\co\\sa\\cls\\MnClsB.java");
		Process p= pb.start();
		CompletableFuture<Process> cp=p.onExit();
		cp.thenAccept(p1->System.out.println("Process terminated with id "+p1.pid()));
		System.out.println(cp.get());
	}

	private static void methB() {
		ProcessHandle ph = ProcessHandle.current();
		long pid=ph.pid();
		System.out.println("The pid is "+pid);
		//snapshot of the current running process info
		ProcessHandle.Info info=ph.info();
		System.out.println(info);
	}

	private static void methA() {
		for(var i=0;i<100;i++) {
			System.out.println("The counter is "+i);
		}
	}
}
