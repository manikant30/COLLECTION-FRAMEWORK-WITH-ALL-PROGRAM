package ArrayList;

import java.util.ArrayList;

public class Demo01 {
	public static void main(String [] args)
	{
		ArrayList al=new ArrayList();
		al.add("Manikant");
		al.add(true);
		al.add(30.12);
		al.add(40);
		al.add(50);
		System.out.println("Heterogeneous elements also store in ArrayList "+al);
		
		ArrayList all=new ArrayList();
		all.add(11);
		all.add(12);
		all.add(10);
		all.add(10);
		all.add(10);
		System.out.println("Duplicate elemets also store in ArrayList "+all);
		
		ArrayList alll=new ArrayList();
		alll.add(10);
		alll.add(20);
		alll.add(30);
		alll.add(40);
		alll.add(null);
		System.out.println("null elemets also store in ArrayList "+alll);
		
		ArrayList al1=new ArrayList();
		al1.add(11);
		al1.add(12);
		al1.add(12);
		al1.add(13);
		al1.add(null);
		System.out.println("Preserve the order of inserstion in ArrayList "+al1);
		
		ArrayList al2=new ArrayList();
		al2.add(0);
		al2.add(1);
		al2.add(2);
		al2.add(3);
		al2.add(4);
		al2.add(5);
		al2.add(6);
		al2.add(7);
		al2.add(8);
		al2.add(9);
		System.out.println("The default capacity of an ArrayList is 10 "+al2);
		
		ArrayList al3=new ArrayList();
		al3.add(0);
		al3.add(1);
		al3.add(2);
		al3.add(3);
		al3.add(4);
		al3.add(5);
		al3.add(6);
		al3.add(7);
		al3.add(8);
		al3.add(9);
		al3.add(10);
		System.out.println("when default value is full then Create new array for New capacity calculation formula = currentCapacity*3/2+1 "+al3);
		//when default capacity is full the this formula (current capacity*3/2+1) make the new array and copy all the previous value to new array.
		//but this formula make the high time complexity because copy of the elements form one array to new array.
	}

}
