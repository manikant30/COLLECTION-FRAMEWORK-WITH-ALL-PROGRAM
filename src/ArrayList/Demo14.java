//methods
//10.clear()
package ArrayList;

import java.util.ArrayList;
public class Demo14 {
	public static void main(String[] args)
	{
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20);
		al1.add(30);
		
		System.out.println(al1);
		al1.clear(); //clear all data 
		System.out.println(al1);
	}

}
