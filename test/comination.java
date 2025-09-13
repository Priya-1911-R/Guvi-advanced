package test;

public class comination {
	    static Integer[] num = {1, 2, 3};
	    static int n = num.length;
	    static boolean[] used = new boolean[n];

	    static void generate(int index) {
	        if (index == n) {
	            boolean first = true;
	            for (int i = 0; i < n; i++) {
	                if (used[i]) {
	                    if (!first) System.out.print(",");
	                    System.out.print(num[i]);
	                    first = false;
	                }
	            }
	            if (!first) System.out.println(); // print only if not empty
	            return;
	        }

	        used[index] = true;
	        generate(index + 1);

	        used[index] = false;
	        generate(index + 1);
	    }

	    public static void main(String[] args) {
	        generate(0);
	  }
	


}
