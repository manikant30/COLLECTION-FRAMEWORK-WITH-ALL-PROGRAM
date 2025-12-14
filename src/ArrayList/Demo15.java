//methods
//11.al1.set(index,value)
package ArrayList;

import java.util.ArrayList;
public class Demo15 {
	public static void main(String[] args)
	{
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20);
		al1.add(30);
		
		al1.set(1,100);//delete and insert the new data
		System.out.println(al1);
		
	}

}
