class odd
{
 public static void main (String[] args)
   {		
       int i =0;
       int num =0;
       //Empty String
       String  primeNumbers = "";

       for (i = 2; i <= 10; i++)         
       { 		  	  
          boolean isprime=true;
		  for (int j=2; j<10; j++)
		  {
			  if (i%j==0)
			  {
				  isprime=false;
				  break;
			  }
		    if(isprime)
			  {
				  System.out.print(i+ " ");
			  }
		  }
	   }
   }
}
   
