package myproject;
public class stringexample {
	public static void main(String args[]) {
		String str="hello this is java class";
		String str1="hello";
		String str2="Hello";
		String str3=" hi how are you";
		String str4="hello";
		String str5="1234";
		String str6="Java234";
		String str7="";
		String str9="    hello java      ";
		System.out.println(str.length());//defines length of a string
		System.out.println(str.toUpperCase());//it converts the string to uppercase which is in lower case
		System.out.println(str.toLowerCase());//converts upper case to lower case. It's return value is string
		System.out.println(str3.charAt(1));//it will count from 0 and counts the char including spaces 
		System.out.println(str1.compareTo(str2));//where it finds the 1st mismach it will sub the 2 string's askivalues return value is int
		System.out.println(str1.compareToIgnoreCase(str2));//it ignores all the mismatched and accepts every string
		System.out.println(str1.concat(str3));//it combines 2 strings
		System.out.println(str1.contains("hel"));//it will check weather it have char or not and returns boolean values
		System.out.println(str2.contentEquals(str4));//It checks if the characters and their sequence are exactly the same
		System.out.println(str1.endsWith("lo"));//it checks weather the string is ending with particular character or not return value is boolean
		System.out.println(str1.equals(str3));//used to compare two strings and returns a boolean value
		System.out.println(str9.indexOf("a"));//it gives the index number of that particular character
		System.out.println(str1.matches("[a-zA-Z0-9]+"));//used to check regular expression
		System.out.println(str5.matches("\\d+"));//+ -> matches one or more characters &  *->  
		System.out.println(str6.matches("[a-zA-Z]+\\d+"));
		System.out.println(str7.isEmpty());//it is empty or not it checks.empty means return true
		System.out.println(String.join("<", str2,str3,str4));//1st saperater 
		System.out.println(String.join(":","hello","hi","how","are"));
		System.out.println(str9.lastIndexOf('l'));//last occurence of the string and its return value is int gives index number
		System.out.println(str1.replace("llo", "pa"));//it has 2 arguments 1st argurment it will search and 2nd it will replace that with it. return value is string
		System.out.println(str7.replaceFirst("ell", "tro"));//returns string
		String str10="hi,how,are,you";
		String str8[]=str10.split(",");
		for(String i:str8) {
			System.out.println(i);
		}
		System.out.println(str6.startsWith("J"));//boolean is it's return value and checks weather it starts with that or not
		System.out.println(str.subSequence(5,13));//it will print the
		char arr[]=str4.toCharArray();//converts strings to char
		System.out.println(arr[0]);
		System.out.println(str9.trim());//removes white spaces from both ends of a string leading and training spaces
		float f=9.87f;
		System.out.println(String.valueOf(f));//any dataype to it's equivalent string
	}
}
//in if if it is true it gives 1 but in compare it gives 0 if it is true. 