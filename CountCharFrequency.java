package CoreJava2;

public class CountCharFrequency {

	public static void main(String[] args) {
		
		
		String str="Lally";
		
		for(int i=0; i<str.length();i++)
		{
			int count=0;
			if(str.indexOf(str.charAt(i)) !=i)
				continue;
			for(int j=0;j<str.length();j++)
			{
				if(str.charAt(i)==str.charAt(j)) {
					count++;
				}
			}
			System.out.println(str.charAt(i)+ " = "+count);
		}

	}

}
