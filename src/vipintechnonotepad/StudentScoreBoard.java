/* Assignment 7: Student Score Board */

package vipintechnonotepad;

class StudentScoreBoard{
	
	void scoreGrade(int score){
		if(score > 90 && score <= 100){
			System.out.println("A+");
		}else if(score > 80 && score <= 90){
			System.out.println("A");
		}else if(score >70 && score <= 80){
			System.out.println("B+");
		}else if(score > 60 && score <= 70){
			System.out.println("B");
		}else if(score >= 50 && score <= 60){ 
			System.out.println("C");
		}else if(score < 50 && score >= 0){
			System.out.println("Work harder");
		}else{
			System.out.println("Invalid score");
		}
	}
	
	public static void main(String[] args){
		StudentScoreBoard studentScoreBoard = new StudentScoreBoard();
		studentScoreBoard.scoreGrade(92);
		studentScoreBoard.scoreGrade(76);
		studentScoreBoard.scoreGrade(23);
		studentScoreBoard.scoreGrade(-19);
		studentScoreBoard.scoreGrade(102);
	}	
}
