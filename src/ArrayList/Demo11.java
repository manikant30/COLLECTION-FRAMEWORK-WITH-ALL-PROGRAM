//methods
//7.al1.isEmpty()
package ArrayList;

import java.util.ArrayList;
public class Demo11 {
	public static void main(String[] args)
	{
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20);
		al1.add(30);
		
		
		System.out.println(al1.isEmpty());//show element present or not in the form of false or true.
		
		ArrayList al2=new ArrayList();
		System.out.println(al2.isEmpty());
	}

}
