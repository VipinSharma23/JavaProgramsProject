// Assignment - 8 : 30th March'2026

package vipintechnonotepad;

class NextedIfDayIndex{
	
	void printDayInfo(int dayIndex){
		if (dayIndex >= 1 && dayIndex <= 5){
			System.out.println("Weekday");
			if (dayIndex == 1){
				System.out.println("Monday is just Friday's awkward cousin who shows up uninvited.");
            }else if (dayIndex == 2){
				System.out.println("Tuesday is proof that the week is still buffering.");
			}else if (dayIndex == 3){
				System.out.println("Wednesday is the week's polite way of saying, 'Hang in there, champ'.");
			}else if (dayIndex == 4){
				System.out.println("Thursday is Friday's teaser trailer - all hype, no release.");
			}else{
				System.out.println("Friday is the universe's way of apologizing for Monday.");
		    }
		}else if (dayIndex == 6 || dayIndex == 7){
			System.out.println("Weekendday");
			if (dayIndex == 6){
				System.out.println("Saturday is when your alarm clock finally respects you.");
            }else {
				System.out.println("Sunday is the sweet dessert before Monday's bitter coffee.");
			}
		}
	    else {
			System.out.println("Invalid input, dayIndex should be bewteen 1 to 7.");
		}
	}
	
	public static void main(String[] args){
		NextedIfDayIndex nextedIfDayIndex = new NextedIfDayIndex();
		nextedIfDayIndex.printDayInfo(2);
		nextedIfDayIndex.printDayInfo(11);
		nextedIfDayIndex.printDayInfo(7);
    }		
}
