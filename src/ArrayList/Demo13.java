//methods
//9.remove()
package ArrayList;

import java.util.ArrayList;
public class Demo13 {
	public static void main(String[] args)
	{
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20);
		al1.add(30);
		
		al1.remove(1); //write which index want to remove form the array.
		System.out.println(al1);
	}

}
