package Strings_Task;
import java.util.*;

public class Desceding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] str= {"cat","dog","tiger","lion"};
		
		Arrays.sort(str,Collections.reverseOrder());
		
		System.out.println(Arrays.toString(str));

	}

}
