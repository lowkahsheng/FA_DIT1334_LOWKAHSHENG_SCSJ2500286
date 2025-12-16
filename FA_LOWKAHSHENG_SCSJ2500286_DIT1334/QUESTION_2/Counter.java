package QUESTION_2;

public class Counter {
	public static void main(String[]args)
	{
		int count = 0;
		for(int i =1; i<= 5; i++)
		{
			count += i;
			if(i%2 ==0)
			{
				System.out.print(i + "-");
			}
		}
		System.out.println("\nFinal Count : "+ count);
	}
}
