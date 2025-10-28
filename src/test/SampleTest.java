/**
 * 
 */
package test;

/**
 * 
 */
public class SampleTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "abcddcba";
		int k = str.length()-1;
		int leftIdx = 0, rightIdx = k;
		System.out.println("func(str, k): " + str + " => k: " + k);
		boolean result = new SampleTest().func(str, leftIdx, rightIdx);
		System.out.println("result: " + result);
		
	}
	
 private boolean func(String str, int leftIndex, int rightIndex) {
		
	int n = str.length()-1;
	boolean result = true;
	
	  // Base case
    if (leftIndex >= rightIndex) 
        return true;
    char leftChar = str.charAt(leftIndex);
    char rightChar = str.charAt(rightIndex);

	printS("leftChar: " + leftChar + " => rightChar: " + rightChar + " => leftIndex: " + leftIndex + " => rightIndex: " + rightIndex);
	
	if(leftChar != rightChar) 
		return false;
	
	result = func(str, leftIndex+1, rightIndex-1);

	return result;
	
 }
	
	private String printS(String s) {
		System.out.println(s);
		return s;
	}

}
