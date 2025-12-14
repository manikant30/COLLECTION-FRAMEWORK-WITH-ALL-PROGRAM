//methods
//4.retainAll()
package ArrayList;

import java.util.ArrayList;
public class Demo08 {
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
		
		al1.retainAll(al2);//common elemet retain
		System.out.println(al1);
	}

}
