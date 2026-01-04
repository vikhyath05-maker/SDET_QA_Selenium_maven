package day44_TestNg3;

import org.testng.annotations.Test;

public class A3_PaymentTest {
	@Test(priority = 1, groups = { "sanity", "Regression", "Functional" })
	public void paymentByCash() {
		System.out.println("payment By Cash");
	}

	@Test(priority = 1, groups = { "sanity", "Regression", "Functional" }, dependsOnMethods = { "paymentByCash" })
	public void paymentByCard() {
		System.out.println("payment By Cash");
	}

}


/*  
    Groups Notes:
    1) Running All Groups
    		<groups>
			<run>
				<include name="sanity" />
				<include name="Functional" />
				<include name="Regression" />
			</run>
		</groups>	
			
	2) Running only sanity
	         <groups>
			<run>
				<include name="sanity" />
			</run>
	      </groups>	
	
	3) Running only Regression
	           <groups>
			<run>
				<include name="Regression" />
			</run>
	         </groups>	
	
	4) Running only Functional	
	   <groups>
			<run>
				<include name="Functional" />
			</run>
	    </groups>	
	 
	 
	5) Running only sanity & Regression
	 <groups>
			<run>
				<include name="sanity" />
				<include name="Regression" />
			</run>
	</groups>	
	
	
	6) Running only sanity & Functional
	 <groups>
			<run>
				<include name="sanity" />
				<include name="Functional" />
			</run>
	   </groups>	
	   
	   
	6) Running only Functional & Regression
	     <groups>
			<run>
				<include name="Functional" />
				<include name="Regression" />
			</run>
	      </groups>	
	      
	        
	7) Running only Functional & sanity
	<groups>
			<run>
				<include name="Functional" />
				<include name="sanity" />
			</run>
		</groups>	
		
 8) Sanity but not Regression
          <groups>
           	<run>
				<include name="sanity" />
				<exclude name="Regression" />
			</run>
		</groups>	
 
 
 9) Exclude only Functional 
     groups>
            <run>
            <exclude name="Functional"/>
             </run>
        </groups>
 

*/