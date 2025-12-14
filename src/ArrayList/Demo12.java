//methods
//8.trimToSize()
package ArrayList;

import java.util.ArrayList;
public class Demo12 {
	public static void main(String[] args)
	{
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20);
		al1.add(30);
		
		al1.trimToSize(); //waste memory remove it.
	}

}
