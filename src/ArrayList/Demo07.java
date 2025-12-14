//method
//3.addAll()
package ArrayList;

import java.util.ArrayList;
public class Demo07 {
	public static void main(String[] args)
	{
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20);
		al1.add(20);
		
		ArrayList al2=new ArrayList();
		al2.add(100);
		al2.add(200);
		al2.add(300);
		
		al1.addAll(1,al2);
		System.out.println(al1);
	}

}
