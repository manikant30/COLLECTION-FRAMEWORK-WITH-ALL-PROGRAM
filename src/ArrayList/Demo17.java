//methods
//12.al1.set( , )

package ArrayList;
import java.util.ArrayList;
public class Demo17 {
	public static void main(String[] args)
	{
		ArrayList al1=new ArrayList();
		al1.add(10);
		al1.add(20);
		al1.add(30);
		al1.add(40);
		al1.add(50);
		al1.add(60);
		
		System.out.println(al1.subList(2, 4));
		
	}

}
