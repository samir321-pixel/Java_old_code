 
 import java.util.concurrent.ExecutorService;  
import java.util.concurrent.Executors;  class ExecutorDemo
 {
	 public static void main(String args [])
	 {
		 Printjob [] jobs= {new Printjob("durga"), new Printjob("durga2"),new Printjob("durga3")};
		 ExecutorService service=Executors.newFixedThreadPool(3);
		 for (Printjob job: jobs)
		 {
			 service.submit(job);
		 }
		 service.shutdown();
	 }
 }
 