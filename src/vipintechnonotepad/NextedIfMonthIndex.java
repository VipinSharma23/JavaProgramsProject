// Assignment - 9 : 30th March'2026

package vipintechnonotepad;

class NextedIfMonthIndex{
	
	void printMonthInfo(int monthIndex){
		if (monthIndex >= 1 && monthIndex <= 3){
			System.out.println("This month belongs to Q1.");
			if (monthIndex == 1){
				System.out.println("January: New beginnings demand bold steps.");
			}else if (monthIndex == 2){
				System.out.println("February: Love is the shortest path to warmth.");
			}else {
				System.out.println("March: Growth starts where comfort ends.");
			}
		}else if (monthIndex >= 4 && monthIndex <= 6){
			System.out.println("This month belongs to Q2.");
			if (monthIndex == 4){
				System.out.println("April: Rain awakens hidden possibilities.");
			}else if (monthIndex == 5){
				System.out.println("May: Bloom where you are planted.");
			}else {
				System.out.println("June: Sunshine fuels fearless dreams.");
			}
		}else if (monthIndex >= 7 && monthIndex <= 9){
			System.out.println("This month belongs to Q3.");
			if (monthIndex == 7){
				System.out.println("July: Freedom thrives in fiery hearts.");
			}else if (monthIndex == 8){
				System.out.println("August: Harvest the fruits of patience.");
			}else {
				System.out.println("September: Change is the season’s greatest teacher.");
			}
		}else if (monthIndex >= 10 && monthIndex <= 12){
			System.out.println("This month belongs to Q4.");
			if (monthIndex == 10){
				System.out.println("October: Shadows remind us of light");
			}else if (monthIndex == 11){
				System.out.println("November: Gratitude turns little into enough.");
			}else {
				System.out.println("December: Endings carve paths for new journeys.");
			}
		}else {
			System.out.println("Invalid input, monthIndex should be bewteen 1 to 12.");
		}
	}	
	public static void main (String[] args){
		NextedIfMonthIndex nextedIfMonthIndex = new NextedIfMonthIndex();
		nextedIfMonthIndex.printMonthInfo(2);
		nextedIfMonthIndex.printMonthInfo(6);
		nextedIfMonthIndex.printMonthInfo(7);
		nextedIfMonthIndex.printMonthInfo(12);
		nextedIfMonthIndex.printMonthInfo(-4);
	}
}
