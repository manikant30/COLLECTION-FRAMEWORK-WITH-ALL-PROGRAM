//(ii)ArrayList(int)
package ArrayList;


import java.util.ArrayList;

public class Demo03 {
	public static void main(String[] args)
	{
		ArrayList al=new ArrayList(11);//parametrized constructor directly make the array when you provide the size in constructor directly array make in one shot.when use the parametrized array then array not depends on default size of ArrayList.
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(100);
		System.out.println(al);
	}

}
