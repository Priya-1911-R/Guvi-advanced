package java17feature;

public class SwitchExpression {
	
		public static void main(String args[]) {
			String day = "SUNDAY";
			
			String type = switch(day) {
				case "SATURDAY", "SUNDAY" ->{ 
					System.out.println("day = "+day);
					yield "Weekend";
				}
				default -> "WeekDay";
			
			};
			System.out.println("type = "+type);
			
			
			switch(day) {
			case "SATURDAY":
			case "SUNDAY":
				System.out.println("");
			}
			
		}
		
		
		
	


}
