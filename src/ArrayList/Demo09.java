//methods
//5.removeAll()
package ArrayList;

import java.util.ArrayList;
public class Demo09 {
	public static void main(String[] args)
	{
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20);
		al1.add(30);
		
		ArrayList al2=new ArrayList();
		al2.add(10);
		al2.add(20);
		al2.add(300);
		
		al1.removeAll(al2);//common elemet will be remove
		System.out.println(al1);
	}

}
