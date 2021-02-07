import java.util.concurrent.ExecutorService;  
import java.util.concurrent.Executors;  
class Printjob implements Runnable 
{  
    String name; 
    Printjob (String name)
	{  
        this.name=name;  
    }  
     public void run() 
	 {  
        System.out.println(name+ "job started by Thread" +Thread.currentThread().getName());  
        try
		{  
		Thread.sleep(6000); 
		} 
		catch (InterruptedException e)
		{ 
		}  
		  System.out.println(name+ "job completed by thread" +Thread.currentThread().getName());
    }  
}
