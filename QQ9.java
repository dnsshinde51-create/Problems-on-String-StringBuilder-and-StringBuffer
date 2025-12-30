package on_StringBuilder_Stringbuffer;

//insert "programming" inside "i love " using String buffer 

public class QQ9 {
	
	public static void main(String[] args) {
		
		StringBuffer str = new StringBuffer("I LOVE ");
		
		str.insert(7, "PROGRAMMING");
		
		System.out.println(str);
	}

}
