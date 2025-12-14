//Constructor in ArrayList
//  (i) ArrayList()
// (ii) ArrayList(int)
//(iii) ArrayList(Collection)

//(i) ArrayList()
package ArrayList;

import java.util.ArrayList;

public class Demo02 {
	public static void main(String[] args)
	{
		ArrayList al=new ArrayList();//this is first zero Parametrized constructor, when default capacity is full then using this formula (newCapacity=currentCapacity*3/2+1) create new array and store the previous array elements in new array so zero parameter constuctor make high time complextity. 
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
