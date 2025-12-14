package ArrayList;

//Accessing Elements
//1.for Loop
//2.for Each Loop
//3.Iterator
//4.Listiterator

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
public class Demo21 {
	public static void main(String[] args)
	{


		//for Loop
		System.out.println("for Loop");

		ArrayList al1=new ArrayList();
		al1.add(1);
		al1.add(2);
		al1.add(3);
		al1.add(4);

		for(int i=0;i<al1.size();i++)
		{
			System.out.println(al1.get(i));
		}




		//for Each Loop
		System.out.println("for Each Loop");

		ArrayList al=new ArrayList();
		al.add(1);
		al.add(2);
		al.add(3);
		al.add(4);


		for(Object Dhoni:al)
		{
			System.out.println(Dhoni);
		}



		//Iterator-moving only forward
		System.out.println("Iterator");

		ArrayList al2=new ArrayList();
		al2.add(1);
		al2.add(2);
		al2.add(3);
		al2.add(4);


		Iterator cursor=al2.iterator();

		while(cursor.hasNext())
		{
			System.out.println(cursor.next());
		}

		
		

		//Listiterator- listiterator moving forward and backward as well.
		
		System.out.println("Listiterator Previous");

		ArrayList al3=new ArrayList();
		al3.add(1);
		al3.add(2);
		al3.add(3);
		al3.add(4);

        ListIterator cursor1=al3.listIterator(al3.size());
        
        while(cursor1.hasPrevious())
        {
           System.out.println(cursor1.previous());
        }
        
        
        
        System.out.println("Listiterator Forword");

		ArrayList al4=new ArrayList();
		al4.add(1);
		al4.add(2);
		al4.add(3);
		al4.add(4);

        ListIterator cursor2=al4.listIterator();
        
        while(cursor2.hasNext())
        {
           System.out.println(cursor2.next());
        }

	}

}
