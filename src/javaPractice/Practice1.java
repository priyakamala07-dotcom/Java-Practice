package javaPractice;

public class Practice1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "madam";
        String Reverse = "";
        
        for(char c : s.toCharArray()){
            Reverse = c + Reverse; 
        }
        System.out.println(Reverse);
        
        if(s.equals(Reverse)){
            System.out.println("S is Palindrome");
        }
        else{
            System.out.println("S is NOT Palindrome");
        }
        
    }
	}


